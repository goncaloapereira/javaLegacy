package novabase.itij.autoonline.stringoperations;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;

public class StringsRepetidas {

	@SuppressWarnings("unused")
	public static void main(String[] args) {
    	
		//String str = args[0];
		String[] temp;
		String username = "";
		 
		/* delimiter */
		String delimiter = " ";
		
		String file = "D:\\duplicados.txt";
		ArrayList<String> list = new ArrayList<String>();

		
		

		//Open a file reader first. It represents a stream to the file.
		java.io.FileReader fr;
		try {
			fr = new FileReader( file );
			java.io.BufferedReader reader = new BufferedReader( fr ) ;
			String line = null ;
			//Now read the file one at a time until you get a null indicating the end
			//of file.
			while( ( line = reader.readLine() ) != null )
			{
				list.add(line.toUpperCase().replaceAll("\"", ""));
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String[] strs = new String[list.size()];
		
		for(int i = 0; i < list.size(); i++)
		{
			strs[i] = (String) list.get(i);
		}
		/*
		for(int i = 0; i < list.size(); i++)
		{
			System.out.println(strs[i]);
		}
		System.out.println(strs.length);
		*/
		

        String[] unique = getUniqueElements(strs);
        System.out.printf("unique = %s%n", Arrays.toString(unique));
        int[] indices = getDuplicateIndices(unique, strs);
        //System.out.printf("indices = %s%n", Arrays.toString(indices));
        System.out.println("results:");
        for(int j = 0; j < indices.length; j++) {
        	if (indices[j] > 1)
        		System.out.printf("%6s occurs %d times%n", unique[j], indices[j]);
        }

    }
 
    private static String[] getUniqueElements(String[] allStrs) {
        String[] temp = new String[allStrs.length]; // null elements
        int count = 0;
        for(int j = 0; j < allStrs.length; j++) {
            if(isUnique(allStrs[j], temp))
                temp[count++] = allStrs[j];
        }
        String[] uniqueStrs = new String[count];
        System.arraycopy(temp, 0, uniqueStrs, 0, count);
        return uniqueStrs;
    }
 
    private static boolean isUnique(String s, String[] array) {
        for(int j = 0; j < array.length; j++) {
            if(array[j] != null && s.equals(array[j]))
                return false;
        }
        return true;
    }
 
    private static int[] getDuplicateIndices(String[] targetStrs, String[] allStrs) {
        int[] indices = new int[targetStrs.length];
        for(int j = 0; j < targetStrs.length; j++) {
            for(int k = 0; k < allStrs.length; k++) {
                if(targetStrs[j].equals(allStrs[k]))
                    indices[j]++;
            }
        }
        return indices;
    }
}

