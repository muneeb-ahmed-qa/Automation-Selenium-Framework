package testproject.utility;

import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v122.network.Network;
import org.openqa.selenium.devtools.v122.network.model.Response;

public class DevToolsListener {
    private static DevTools devTools = null;

    public DevToolsListener(DevTools devTools) {
        DevToolsListener.devTools = devTools;
    }

    public static void captureNetworkResponses() {
        devTools.addListener(Network.responseReceived(), response -> {
            Response res = response.getResponse();
            System.out.println("URL: " + res.getUrl());
            System.out.println("Status Code: " + res.getStatus());

            // Validate API response for the required endpoint
            if (res.getUrl().contains("/your-api-endpoint")) { // Replace with actual API path
                if (res.getStatus() == 400) {
                    System.out.println("Test Failed: API returned 400 Bad Request");
                } else if (res.getStatus() == 200) {
                    System.out.println("Test Passed: API returned 200 OK");
                }
            }
        });
    }
}
