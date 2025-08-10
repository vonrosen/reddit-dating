/*
  Copyright 2025, RDating. All rights reserved.
*/
package org.affinity.rdating.service;

import org.springframework.stereotype.Service;

@Service
public class HtmlPageService {

  public String getWelcomeScreenHtml(String redirectUrl) {
    String html =
        """
<!DOCTYPE html>
<html lang=\"en\">
<head>
    <meta charset=\"UTF-8\">
    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">
    <title>RDating</title>
    <style>
        body { background: #f0f4f8; margin: 0; font-family: Arial, sans-serif; }
        .container { position: relative; height: 100vh; display: flex; flex-direction: column; align-items: center; justify-content: center; }
        .phone { width: 120px; height: 240px; background: #fff; border-radius: 30px; box-shadow: 0 8px 32px rgba(0,0,0,0.2); position: absolute; top: 50%; transform: translateY(-50%); }
        .phone-left { left: 20%; }
        .phone-right { right: 20%; }
        .welcome-text { font-size: 2.5rem; color: #2d3a4b; margin-bottom: 20px; text-shadow: 2px 2px 4px rgba(0,0,0,0.5); }
        .heart { font-size: 3rem; color: #0077ff; margin-bottom: 20px; }
    </style>
</head>
<body>
    <div class=\"container\">
        <div class=\"phone phone-left\"></div>
        <div class=\"phone phone-right\"></div>
        <div class=\"welcome-text\">Welcome to RDating</div>
        <div class=\"heart\">💙</div>
    </div>
    <script>
        setTimeout(function() {
            window.location.href = '" + redirectUrl + "';
        }, 3000);
    </script>
</body>
</html>
""";
    return html;
  }
}
