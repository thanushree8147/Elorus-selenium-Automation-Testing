package qsp.elorus.dataproviders;
/* class for Dataprovider */

import org.testng.annotations.DataProvider;

import qsp.elorus.generic.basetest;
import qsp.elorus.generic.webActionUtil;

public class elorusDataproviders {
@DataProvider
public Object demoDataprovider() {
	Object[] data = {"Disha", 100, 25.5f, true};
	return data;
}
@DataProvider(parallel = true)
public Object[][] elorousLoginDP()
{
    Object[][] data = new Object[3][2];
    // 1st user
    data[0][0] = "thanushree@gmail.com";
    data[0][1] = "Thanu@8147";
    // 2nd user
    data[1][0] = "thanushree516@gmail.com";
    data[1][1] = "Thanu@0501";
    // 3rd user
    data[2][0] = "thanushree0501@gmail.com";
    data[2][1] = "Thanu@153554";
    return data;
}
@DataProvider
public Object[][]elorusAddContactDP(){
	Object[][] data = new Object[1][6];
	String path = basetest.ExcelPath, sn = "Elorus";
	data[0][0] =webActionUtil.getData(path, sn, 1, 0);
	data[0][1] = webActionUtil.getData(path, sn, 1, 1);
	data[0][2] = webActionUtil.getData(path, sn, 1, 2);
	data[0][3] =webActionUtil.getData(path, sn, 1, 3);
	data[0][4] =webActionUtil.getData(path, sn, 1, 4);
	data[0][5] = webActionUtil.getData(path, sn, 1, 5);
	return data;
}
}
