package com.nms.xmlproject.util;

import com.nms.xmlproject.entity.User;
import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class XmlParserUtil {

    public static List<User> parseXML(String filePath) {

        List<User> userList = new ArrayList<>();

        try {
            File file = new File(filePath);

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            Document document = builder.parse(file);
            document.getDocumentElement().normalize();

            // Get all <user> nodes
            NodeList nodeList = document.getElementsByTagName("user");

            for (int i = 0; i < nodeList.getLength(); i++) {

                Node node = nodeList.item(i);

                if (node.getNodeType() == Node.ELEMENT_NODE) {

                    Element element = (Element) node;

                    User user = new User();

                    // Read values from each <user>
                    String id = element.getElementsByTagName("id").item(0).getTextContent();
                    String name = element.getElementsByTagName("name").item(0).getTextContent();
                    String email = element.getElementsByTagName("email").item(0).getTextContent();

                    // Set values
                    user.setId(Long.parseLong(id));   // ⚠️ use Long
                    user.setName(name);
                    user.setEmail(email);

                    userList.add(user);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return userList;
    }
}


/*
   Purpose of util (simple)
🔁 Reuse parsing code anywhere
🧹 Keep service clean
🧠 Better design (good for interviews/viva)


⚖️ With vs Without

Without util (simple project):

XmlService → parsing + logic

With util (better design):

XmlService → calls util  
XmlParserUtil → parsing only
*/
