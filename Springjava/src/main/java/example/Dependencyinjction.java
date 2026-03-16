package example;



class EmailService{
    void send(String message){
        System.out.println("Email sent : " + message);
    }
}
class UserService{
    private EmailService emailserv;
    
    //dependency is injection from the constructor
    public UserService(EmailService emailserv){
        this.emailserv = emailserv;
    }
    void registerUser(String name){
        System.out.println("User " + name + " Register successfullyy....!");
        emailserv.send("Welcome " + name);
    }
}

public class Dependencyinjction {
	public static void main(String[] args) {
		EmailService email = new EmailService();
		UserService service = new UserService(email);
		service.registerUser("Ravi teja");
}
}
