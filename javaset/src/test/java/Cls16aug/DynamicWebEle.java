package Cls16aug;

public class DynamicWebEle {
	
	/* Dynamic web elements - values keeping changing and they have alphanum values
	 * to handle this we use regular expressions (4types)
	 * example:
	 * starts with
        //input[@id = 'id_43546']
        //input[@id = 'id_67769']
        //input[@id = 'id_45545']
     * ends with
	    //input[@id = '56566_name']
        //input[@id = '78999_name']
        //input[@id = '32344_name']
	 * 1.starts-with .... //input[starts-with(@id),'id_']
	 * 2.ends-with....  //input[ends-with(@id),'_name']
	 * 3.contains text....//a[contains(text(),'name']
	 * 4.clubbing of attributes .....//button[@name='login' and @type='submit']
	   */

	public static void main(String[] args) {
		

	}

}
