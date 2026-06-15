package util;

import java.util.logging.LogRecord;
import java.util.logging.Filter;

public class LibroFilter implements Filter {

	@Override
	public boolean isLoggable(LogRecord record) {
		// TODO Auto-generated method stub
		boolean crearlog = false;
		
		if(record.getMessage() != null && record.getMessage().contains("GUARDA")) {
			crearlog = true;
		}
		
		return crearlog;
	}
	
	

}
