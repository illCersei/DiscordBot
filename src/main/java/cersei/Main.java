package cersei;

import io.github.cdimascio.dotenv.Dotenv;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.requests.GatewayIntent;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception
    {
        Dotenv dotenv = Dotenv.load();

        var builder = JDABuilder.createDefault(dotenv.get("TOKEN"))
                .enableIntents(GatewayIntent.MESSAGE_CONTENT)
                .build();
        builder.addEventListener(new MyListener());
    }
}