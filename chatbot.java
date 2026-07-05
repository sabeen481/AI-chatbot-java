package AI;
import java.util.Scanner;

public class chatbot{
	private String getBotResponse(String message) {

	    message = message.toLowerCase();

	    if(message.contains("hello") || message.contains("hi")) {
	        return "Hello! Welcome to our Beauty Salon. How can I help you today?";
	    }
	        else if(message.contains("services")) {
		        return "We provide hair styling, facials, makeup, manicures, pedicures, and skincare treatments.";
		    }

		    else if(message.contains("products do you use")) {
		        return "We use high-quality and trusted beauty products from well-known brands to ensure the best results.";
		    }

		    else if(message.contains("timing") || message.contains("hours")) {
		        return "Our salon is open from 9:00 AM to 9:00 PM, Monday to Saturday.";
		    }

		    else if(message.contains("location") || message.contains("address")) {
		        return "We are located at Main Shahrah-e-Faisal, Karachi, Pakistan.";
		    }

		    else if(message.contains("appointment")) {
		        return "Yes, appointments can be booked by phone or by visiting our salon.";
		    }
		    else if(message.contains("price")) {
		        return "Our service prices start from $20 and vary depending on the service.";
		    }

		    else if(message.contains("thanks")) {
		        return "You're welcome! We are happy to help you.";
		    }

		    else {
		        return "Sorry, I didn't understand your question. Please ask about services, products, prices, timings, or appointments.";
		    }
	    }
	
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        chatbot bot = new chatbot();

        System.out.println("Beauty Salon Chatbot Started!");

        while(true) {
            System.out.print("You: ");
            String userInput = sc.nextLine();

            System.out.println("Bot: " + bot.getBotResponse(userInput));

            if(userInput.equalsIgnoreCase("bye"))
                break;
        }

        sc.close();
	   
	}
}