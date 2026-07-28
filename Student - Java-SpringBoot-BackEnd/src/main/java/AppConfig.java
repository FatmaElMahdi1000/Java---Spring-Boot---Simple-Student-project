//Used for adding: classes that are built in java to our
//IOC springboot container to be used as beans when needed
//for example Random() in util or ObjectMapper

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    //We can read inside it sth from the environment variable
    //from Application.properties
    //If reading from "properites file" we use @Value annotation
    @Value("${app.company}") //so spring boot knows how to connect "Company" to "app.company name in properties"
    private String company;

    @Value("${app.owner}")
    private String owner;

    @Value("${app.version}")
    private String version;


    //NOTE BELOW FUNCTION WILL NEVER GET EXECUTED AS IT"S NOT
    //PART OF A BEAN, Meaning it's not part of the container
    //Only get executed if we call it inside the bean func below it
    //in that case the company name will get changed
    public void CompanyChange()
    {
        company = "EEE";
        System.out.println(company);
    }

    //Why @Bean only is with Configured classes otherwise we use
    //@Component:
    @Bean //so Springboot knows that this function will get inserted into the IOC Container
    //NOTE: @Bean MUST RETURN SOMETHING, IT DOES NOT RETURN VOID
    public String print ()
    {
        System.out.println(company);
        System.out.println(version);
        System.out.println(version);
        return owner + "@" + company + " Version: "  + "@" + version;
    }


}
