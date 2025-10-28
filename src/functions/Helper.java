package functions;

import ch.ivyteam.ivy.bpm.error.BpmError;

import java.util.ArrayList;
import java.util.List;


public class Helper {
	public static List<Throwable> getTechnicalCauseList(BpmError e) {
	    List<Throwable> lstThrowables = new ArrayList<>();
	    Throwable cause = e.getTechnicalCause();
	    
	    int maxDepth = 100;
	    int counter = 0;

	    while (cause != null && counter < maxDepth) {
	        lstThrowables.add(cause);
	        cause = cause.getCause();
	        counter++;
	    }
	    return lstThrowables;
	    }
	public static String getTechnicalCauseStack(BpmError e)  {
		List<Throwable> lstThrowables = getTechnicalCauseList(e);
		String result = "\n";
		
		for (Throwable t : lstThrowables) {
			result += "__" + t.getClass().getName() + ":__\n" + t.getMessage() + "\n\n";
		}
		
		return result;
	}
	public static Boolean equalsInPart(String textToSearchIn, String partToSeachFor) {
		
		textToSearchIn = textToSearchIn.toLowerCase();
		partToSeachFor = partToSeachFor.toLowerCase();
		
		if (partToSeachFor.startsWith("^") && partToSeachFor.endsWith("^")) {
			return textToSearchIn.equals(partToSeachFor.substring(1,partToSeachFor.length()-1));
		
		} else if (partToSeachFor.startsWith("^")) {
			return textToSearchIn.startsWith(partToSeachFor.substring(1));
		
		} else if (partToSeachFor.endsWith("^")) {
			return textToSearchIn.endsWith(partToSeachFor.substring(0,partToSeachFor.length()-1));
			
		} else {
			return textToSearchIn.contains(partToSeachFor);
		}
		
		
	}
}

