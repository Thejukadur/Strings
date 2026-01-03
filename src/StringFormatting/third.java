package StringFormatting;


import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class third {
	public static void main(String[] args) {
//		NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(new Locale("us","US"));
//		System.out.println(currencyFormatter.format(100000000));
		Date today = new Date();
//		DateFormat formattedDate = DateFormat.getDateInstance(DateFormat.FULL, new Locale("br","Br"));
//		System.out.println(formattedDate.format(today));
		SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy");
		System.out.println(sdf.format(today));
		
		
	}
}