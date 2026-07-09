package actions.methods;

import base.Utils;
import driver.AppDriver;
import pageobjects.Assistpagelocator;

public class Assist extends BasePage {
Assistpagelocator locator = new Assistpagelocator();
   // private final LocatorReader loc = new LocatorReader("AssistContent.json");

     public void clickAssist() {
        Utils.safeClick(locator.assist());
    }

    public void clickFeedback() {
        Utils.safeClick(locator.feedback());
    }

    public void enterDescription() {
        Utils.safeClick(locator.description());
        Utils.sendKeys(locator.description(), Utils.getJsonData("Assistdata", "feedbackMessage"));
    }

    public void clickReportIssue() {
        Utils.safeClick(locator.reportIssue());
    }

    public void clickPrivacy() {
        Utils.safeClick(locator.privacy());
    }

    public void clickTerms() {
        Utils.safeClick(locator.terms());
    }

    public void clickPrivacyNotice() {
        Utils.safeClick(locator.privacyNotice());
    }

    public void openUserManual() {
        Utils.safeClick(locator.userManual());
        AppDriver.getDriver().navigate().back();
    }

    public void openLockdown() {
        Utils.safeClick(locator.lockdown());
        AppDriver.getDriver().navigate().back();
    }

    public void openRoadsideAssist() {
        Utils.safeClick(locator.roadsideAssist());
        AppDriver.getDriver().navigate().back();
        AppDriver.getDriver().navigate().back();
    }

    public void openUvSquadron() {
        Utils.safeClick(locator.uvSquadron());
        AppDriver.getDriver().navigate().back();
    }

    public void openContactUs() {
        Utils.safeClick(locator.contactUs());
        AppDriver.getDriver().navigate().back();
        AppDriver.getDriver().navigate().back();
    }
}



//    private By assist() {
//     return By.xpath(loc.getValue("Android", "Assist", "assist"));
// }

// private By feedback() {
//     return AppiumBy.accessibilityId(
//             loc.getValue("Android", "Assist", "feedback"));
// }

// private By description() {
//     return By.xpath(
//             loc.getValue("Android", "Assist", "description"));
// }

// private By reportIssue() {
//     return AppiumBy.accessibilityId(
//             loc.getValue("Android", "Assist", "reportIssue"));
// }

// private By privacy() {
//     return AppiumBy.accessibilityId(
//             loc.getValue("Android", "Assist", "privacy"));
// }

// private By privacyNotice() {
//     return AppiumBy.accessibilityId(
//             loc.getValue("Android", "Assist", "privacyNotice"));
// }

// private By terms() {
//     return AppiumBy.accessibilityId(
//             loc.getValue("Android", "Assist", "termsAndConditions"));
// }

// private By userManual() {
//     return AppiumBy.accessibilityId(
//             loc.getValue("Android", "Assist", "userManual"));
// }

// private By lockdown() {
//     return AppiumBy.accessibilityId(
//             loc.getValue("Android", "Assist", "lockdown"));
// }

// private By roadsideAssist() {
//     return AppiumBy.accessibilityId(
//             loc.getValue("Android", "Assist", "roadsideAssist"));
// }

// private By uvSquadron() {
//     return AppiumBy.accessibilityId(
//             loc.getValue("Android", "Assist", "uvSquadron"));
// }

// private By contactUs() {
//     return AppiumBy.accessibilityId(
//             loc.getValue("Android", "Assist", "contactUs"));
// }

    // ---------- ACTIONS ----------

//     public void clickAssist() {
//         Utils.safeClick(locator.assist());
//     }

//     public void clickFeedback() {
//         Utils.safeClick(feedback());
//     }

//     public void enterDescription() {
//         Utils.safeClick(description());
//         Utils.sendKeys(description(), Utils.getJsonData("feedbackMessage"));
//     }

//     public void clickReportIssue() {
//         Utils.safeClick(reportIssue());
//     }

//     public void clickPrivacy() {
//         Utils.safeClick(privacy());
//     }

//     public void clickTerms() {
//         Utils.safeClick(terms());
//     }

//     public void clickPrivacyNotice() {
//         Utils.safeClick(privacyNotice());
//     }

//     public void openUserManual() {
//         Utils.safeClick(userManual());
//         AppDriver.getDriver().navigate().back();
//     }

//     public void openLockdown() {
//         Utils.safeClick(lockdown());
//         AppDriver.getDriver().navigate().back();
//     }

//     public void openRoadsideAssist() {
//         Utils.safeClick(roadsideAssist());
//         AppDriver.getDriver().navigate().back();
//         AppDriver.getDriver().navigate().back();
//     }

//     public void openUvSquadron() {
//         Utils.safeClick(uvSquadron());
//         AppDriver.getDriver().navigate().back();
//     }

//     public void openContactUs() {
//         Utils.safeClick(contactUs());
//         AppDriver.getDriver().navigate().back();
//         AppDriver.getDriver().navigate().back();
//     }
 


