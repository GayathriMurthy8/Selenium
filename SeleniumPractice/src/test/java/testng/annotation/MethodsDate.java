package testng.annotation;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class MethodsDate {
public String dateAndTime() {
	Calendar c = Calendar.getInstance();
	Date date = c.getTime();
	SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy hh-mm-ss");
	String finaldate = sdf.format(date);
	return finaldate;
	
}
}
