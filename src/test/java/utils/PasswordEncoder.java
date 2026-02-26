package utils;

public class PasswordEncoder {

	public static void main(String[] args) throws Exception  {
		
		String text = "Wyndham07$";
		byte[] encodedText = text.getBytes("UTF-8");
		System.out.println("Encoded Password is: " + encodedText);
		
		String decodedText = new String(encodedText, "UTF-8"); // Charset with which bytes were encoded 
		System.out.println("Original Password is: " + decodedText);
	}

}
