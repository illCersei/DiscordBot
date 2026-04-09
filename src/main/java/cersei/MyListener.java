package cersei;

import io.github.cdimascio.dotenv.Dotenv;
import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.entities.channel.middleman.MessageChannel;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

import java.sql.*;

public class MyListener extends ListenerAdapter
{
    @Override
    public void onMessageReceived(MessageReceivedEvent event)
    {
        if (event.getAuthor().isBot()) return;
        // We don't want to respond to other bot accounts, including ourself
        Message message = event.getMessage();
        String content = message.getContentRaw();
        // getContentRaw() is an atomic getter
        // getContentDisplay() is a lazy getter which modifies the content for e.g. console view (strip discord formatting)
        if (content.equals("!ping"))
        {
            MessageChannel channel = event.getChannel();
            channel.sendMessage("Pong!").queue(); // Important to call .queue() on the RestAction returned by sendMessage(...)
        }

        if (event.getMessage().getContentRaw().equals("!test")) {
            String userId = event.getAuthor().getId();
            Dotenv dotenv = Dotenv.load();

            // Example JDBC retrieval (Simplified)
            try (Connection conn = DriverManager.getConnection(dotenv.get("URL"), dotenv.get("USER"), dotenv.get("PASSWORD"))) {
                PreparedStatement st = conn.prepareStatement("SELECT * FROM users");
                ResultSet rs = st.executeQuery();

                while (rs.next()) {
                    String emails = rs.getString("email");
                    event.getChannel().sendMessage(emails).queue();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}