package com.nms.xmlproject.service;

import com.nms.xmlproject.entity.User;
import com.nms.xmlproject.util.XmlParserUtil;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class XmlService {

    public List<User> parseXML() {

        String path = "src/main/resources/sample.xml";

        // Now returns list of users
        return XmlParserUtil.parseXML(path);
    }
}

/* used for
  (Parse XML → Convert to Object) 
 */
 