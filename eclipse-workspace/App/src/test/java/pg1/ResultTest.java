package pg1;
import org.testng.Assert;


public class ResultTest {
	
	public static void testInvalid() {
		Assert.assertEquals(Result.display(-5),"Invalid");
	}
	
	public static void testFail() {
		Assert.assertEquals(Result.display(30),"Fail");
	}
	
	public static void testPass() {
		Assert.assertEquals(Result.display(80),"pass");
	}

}
