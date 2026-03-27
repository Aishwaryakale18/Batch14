package Pom;

import org.testng.annotations.Test;

import com.crm.pom.Dashboard;

import BaseClass.OrangeHrmBaseClass;

public class DashboardTest extends OrangeHrmBaseClass {

@Test
public void dashboardTest() throws InterruptedException {

Dashboard dp = new Dashboard(driver);

// Admin
dp.getAdmin().click();
Thread.sleep(2000);

// PIM
dp.getPim().click();
Thread.sleep(2000);

// Directory
dp.getDirectory().click();
Thread.sleep(2000);

// Leave
dp.getLeave().click();
Thread.sleep(2000);

// Assign Leave
dp.getAssignLeave().click();
Thread.sleep(2000);

// My Leave
dp.getMyLeave().click();
Thread.sleep(2000);

// Apply Leave
dp.getApplyLeave().click();
Thread.sleep(2000);

// Leave List
dp.getLeaveList().click();
Thread.sleep(2000);

// Performance
dp.getPerformance().click();
Thread.sleep(2000);

// Logout
dp.getUserDropDown().click();
dp.getLogout().click();

}
}