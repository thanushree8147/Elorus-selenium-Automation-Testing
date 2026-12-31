package qsp.elorus.listener;

import org.testng.ITestListener;
import org.testng.ITestResult;

import qsp.elorus.generic.basetest;

public class elorusListener  implements ITestListener{
@Override
public void onTestFailure(ITestResult result) {
	String fSName = result.getMethod().getMethodName();
	basetest.actionUtil.CaptureScreenShot(fSName);
}
}
