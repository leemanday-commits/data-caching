package com.ancestry.search.services.datacaching.web;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping(path = "/", produces = MediaType.TEXT_HTML_VALUE)
    public String home() {
        return """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                  <meta charset="UTF-8"/>
                  <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
                  <title>data-caching</title>
                  <style>
                    body { font-family: sans-serif; max-width: 800px; margin: 40px auto; padding: 0 20px; color: #333; }
                    h1   { border-bottom: 2px solid #4a90e2; padding-bottom: 8px; }
                    h2   { margin-top: 32px; color: #4a90e2; }
                    a    { color: #4a90e2; text-decoration: none; }
                    a:hover { text-decoration: underline; }
                    code { background: #f4f4f4; padding: 2px 6px; border-radius: 3px; font-size: 0.9em; }
                    .endpoint { margin: 8px 0; }
                    .method  { display: inline-block; background: #61affe; color: #fff;
                                border-radius: 3px; padding: 2px 8px; font-size: 0.85em;
                                font-weight: bold; margin-right: 8px; min-width: 40px;
                                text-align: center; }
                    .path    { font-family: monospace; }
                    .note    { color: #666; font-size: 0.9em; margin-left: 8px; }
                  </style>
                </head>
                <body>
                  <h1>data-caching</h1>
                  <p>Local data caching service. Serves cached data entries by environment and identifier.</p>

                  <h2>Documentation</h2>
                  <ul>
                    <li><a href="/swagger-ui.html">Swagger UI</a> — interactive API explorer</li>
                    <li><a href="/v3/api-docs">OpenAPI JSON</a> — raw API spec</li>
                  </ul>

                  <h2>Examples</h2>
                  <p>Identifier can be the numeric id (e.g. <code>1000</code>) or the string name (e.g. <code>name3E8</code>).<br/>
                  Environments: <code>dev</code>, <code>stage</code>, <code>live</code>.</p>

                  <div class="endpoint">
                    <span class="method">GET</span>
                    <a class="path" href="/v1/metadata/collection/live/1000/collection_vitals">
                      /v1/metadata/collection/live/1000/collection_vitals
                    </a>
                    <span class="note">— lookup by numeric id, live environment</span>
                  </div>
                  <div class="endpoint">
                    <span class="method">GET</span>
                    <a class="path" href="/v1/metadata/collection/live/name3E8/collection_vitals">
                      /v1/metadata/collection/live/name3E8/collection_vitals
                    </a>
                    <span class="note">— lookup by name, live environment</span>
                  </div>
                  <div class="endpoint">
                    <span class="method">GET</span>
                    <a class="path" href="/v1/metadata/collection/stage/1000/collection_vitals">
                      /v1/metadata/collection/stage/1000/collection_vitals
                    </a>
                    <span class="note">— lookup by numeric id, stage environment</span>
                  </div>
                  <div class="endpoint">
                    <span class="method">GET</span>
                    <a class="path" href="/v1/metadata/collection/dev/1000/collection_vitals">
                      /v1/metadata/collection/dev/1000/collection_vitals
                    </a>
                    <span class="note">— lookup by numeric id, dev environment</span>
                  </div>

                  <h2>Health</h2>
                  <div class="endpoint">
                    <span class="method">GET</span>
                    <a class="path" href="/actuator/health">/actuator/health</a>
                  </div>
                </body>
                </html>
                """;
    }
}
