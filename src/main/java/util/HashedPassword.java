package util;
import org.mindrot.jbcrypt.BCrypt;
public class HashedPassword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		String plainPassword = "vrunda#123";
		String hashed = BCrypt.hashpw(plainPassword, BCrypt.gensalt());
		
		String profPassword = "Prof#123";
		String hashed2 = BCrypt.hashpw(plainPassword, BCrypt.gensalt());

		System.out.println(hashed);
		System.out.println(hashed2);
	}

}
