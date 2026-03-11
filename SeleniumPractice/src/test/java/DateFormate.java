import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateFormate {
public static void main(String[] args) {
	Calendar c = Calendar.getInstance();
	Date date = c.getTime();
	System.out.println(date);
	SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy & hh-mm-ss");
	String finaldate = sdf.format(date);
	System.out.println(finaldate);
}
}
