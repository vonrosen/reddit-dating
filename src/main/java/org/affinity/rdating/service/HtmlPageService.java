/*
  Copyright 2025, RDating. All rights reserved.
*/
package org.affinity.rdating.service;

import org.springframework.stereotype.Service;

@Service
public class HtmlPageService {

  public String getWelcomeScreenHtml(String redirectUrl) {
    StringBuilder sb = new StringBuilder();
    sb.append("<!DOCTYPE html>\n");
    sb.append("<html lang=\"en\">\n");
    sb.append("<head>\n");
    sb.append("    <meta charset=\"UTF-8\">\n");
    sb.append("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
    sb.append("    <title>Phone Dating Animation</title>\n");
    sb.append("    <style>\n");
    sb.append(
        "        body { margin: 0; padding: 0; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); height: 100vh; display: flex; justify-content: center; align-items: center; overflow: hidden; }\n");
    sb.append(
        "        .container { position: relative; width: 100%; height: 100%; display: flex; justify-content: center; align-items: center; }\n");
    sb.append(
        "        .phone { width: 70px; height: 140px; background: #2c2c2c; border-radius: 25px; position: absolute; display: flex; justify-content: center; align-items: center; box-shadow: 0 8px 25px rgba(0,0,0,0.4); border: 1px solid #1a1a1a; }\n");
    sb.append(
        "        .phone::before { content: ''; width: 54px; height: 108px; background: #fff; border: 1px solid #ddd; border-radius: 20px; position: relative; box-shadow: inset 0 0 10px rgba(0,0,0,0.1); }\n");
    sb.append(
        "        .phone::after { content: ''; width: 8px; height: 8px; background: #333; border-radius: 50%; position: absolute; top: 15px; z-index: 2; }\n");
    sb.append("        .phone-left { left: -100px; animation: moveLeft 3s ease-in-out 1; }\n");
    sb.append("        .phone-right { right: -100px; animation: moveRight 3s ease-in-out 1; }\n");
    sb.append(
        "        .heart { position: absolute; font-size: 60px; color: #0066ff; opacity: 0; animation: heartBeat 3s ease-in-out 1; z-index: 10; }\n");
    sb.append(
        "        .welcome-text { position: absolute; font-size: 28px; color: #0066ff; opacity: 0; animation: heartBeat 3s ease-in-out 1; z-index: 10; font-family: Arial, sans-serif; font-weight: bold; text-shadow: 2px 2px 4px rgba(0,0,0,0.3); top: calc(50% + 40px); }\n");
    sb.append(
        "        @keyframes moveLeft { 0% { left: -100px; } 40% { left: calc(50% - 50px); } 60% { left: calc(50% - 50px); } 100% { left: -100px; } }\n");
    sb.append(
        "        @keyframes moveRight { 0% { right: -100px; } 40% { right: calc(50% - 50px); } 60% { right: calc(50% - 50px); } 100% { right: -100px; } }\n");
    sb.append(
        "        @keyframes heartBeat { 0% { opacity: 0; transform: scale(0); } 40% { opacity: 1; transform: scale(1.2); } 50% { opacity: 1; transform: scale(1); } 60% { opacity: 1; transform: scale(1.2); } 70% { opacity: 1; transform: scale(1); } 100% { opacity: 0; transform: scale(0); } }\n");
    sb.append(
        "        .title { position: absolute; top: 50px; color: white; font-family: Arial, sans-serif; font-size: 24px; text-align: center; text-shadow: 2px 2px 4px rgba(0,0,0,0.5); }\n");
    sb.append("    </style>\n");
    sb.append("</head>\n");
    sb.append("<body>\n");
    sb.append("    <div class=\"container\">\n");
    sb.append("        <div class=\"phone phone-left\"></div>\n");
    sb.append("        <div class=\"phone phone-right\"></div>\n");
    sb.append("        <div class=\"welcome-text\">Welcome to Upvote Dating</div>\n");
    sb.append("        <div class=\"heart\">💙</div>\n");
    sb.append("    </div>\n");
    sb.append("    <script>\n");
    sb.append("        setTimeout(function() {\n");
    sb.append("            window.location.href = '").append(redirectUrl).append("';\n");
    sb.append("        }, 3000);\n");
    sb.append("    </script>\n");
    sb.append("</body>\n");
    sb.append("</html>\n");
    return sb.toString();
  }
}
