
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
public class Main {

    public static void main(String[] args) throws JsonProcessingException {
        // serialization - make something a series
        Address address = new Address("1 Main", "New York, New York", "'merica");
        Person person1 = new Person(1, "Zia Jansen", address);

        // SERIALIZE object to JSON
        ObjectMapper objectMapper = new ObjectMapper();
        String json = objectMapper.writeValueAsString(person1);
        // chain call to pretty printer
//        String json = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(person1);
        System.out.println(json);

        // DE-SERIALIZE JSON (string) back to a Java object
        Person person2 = objectMapper.readValue(json, Person.class);

        System.out.println();
    }
}
