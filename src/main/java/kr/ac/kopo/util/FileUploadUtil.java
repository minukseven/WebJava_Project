package kr.ac.kopo.util;

import java.io.File;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;

/**
 * 사진 파일 업로드 처리
 * - 화면 : <form method="post" enctype="multipart/form-data"> + <input type="file" name="...">
 * - 서블릿 : DispatcherServlet 에 @MultipartConfig 가 있어야 request.getPart() 를 쓸 수 있다
 * - 저장 위치 : webapp/images 폴더 (화면에서 /images/파일명 으로 바로 보여줄 수 있도록)
 */
public class FileUploadUtil {

	/** 업로드할 수 있는 최대 크기 : 5MB */
	public static final long MAX_SIZE = 5 * 1024 * 1024;

	/**
	 * 업로드된 이미지를 images 폴더에 저장한다
	 * @param request  multipart 요청
	 * @param partName 화면의 <input type="file"> 의 name
	 * @param memberId 로그인한 회원 아이디 (저장 파일명 앞에 붙인다)
	 * @return 저장한 파일명, 파일을 선택하지 않았으면 null
	 * @throws IllegalArgumentException 확장자나 크기가 맞지 않을 때 (예외 메세지를 사용자에게 안내)
	 */
	public static String saveImage(HttpServletRequest request, String partName, String memberId) throws Exception {

		// 파일 업로드 폼이 아니면 저장할 파일이 없다
		String contentType = request.getContentType();
		if(contentType == null || !contentType.startsWith("multipart/form-data")) {
			return null;
		}

		Part part = request.getPart(partName);

		// 파일을 선택하지 않은 경우
		if(part == null || part.getSize() == 0) {
			return null;
		}

		// 1. 크기 검사
		if(part.getSize() > MAX_SIZE) {
			throw new IllegalArgumentException("사진은 5MB 이하만 올릴 수 있습니다.");
		}

		// 2. 확장자 검사 (jpg, jpeg, png)
		String originName = part.getSubmittedFileName();
		if(originName == null) {
			originName = "";
		}
		String ext = "";
		int dot = originName.lastIndexOf(".");
		if(dot != -1) {
			ext = originName.substring(dot + 1).toLowerCase();
		}
		if(!ext.equals("jpg") && !ext.equals("jpeg") && !ext.equals("png")) {
			throw new IllegalArgumentException("사진은 jpg, jpeg, png 파일만 올릴 수 있습니다.");
		}

		// 3. 저장 파일명 : 아이디_현재시간.확장자 (같은 이름의 파일이 겹치지 않도록, 한글 파일명 문제도 없앰)
		String saveName = memberId + "_" + System.currentTimeMillis() + "." + ext;

		// 4. 서버의 images 폴더에 저장
		String saveDir = request.getServletContext().getRealPath("/images");
		File dir = new File(saveDir);
		if(!dir.exists()) {
			dir.mkdirs();
		}
		part.write(saveDir + File.separator + saveName);

		return saveName;
	}
}
