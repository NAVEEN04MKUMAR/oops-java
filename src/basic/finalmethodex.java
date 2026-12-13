package basic;
//when the method is the final we can't the override the subclass 

class Bank{
	//after the public if we put the final as the keyword then get the error 
	public  void securitypolicy() {
		System.out.println("bank security policy multifactor authentication required");
		}
}
class HDFC extends Bank{
	public void securitypolicy() {
      System.out.println("new security policy");   
	}
}
public class finalmethodex {

	public static void main(String[] args){
		HDFC h=new HDFC();
		h.securitypolicy();		
	}
}
//when we don't hava the final new security policy
//

//when we have the final Exception in thread "main" java.lang.IncompatibleClassChangeError: class basic.HDFC overrides final method basic.Bank.securitypolicy()V
//at java.base/java.lang.ClassLoader.defineClass1(Native Method)
//at java.base/java.lang.ClassLoader.defineClass(ClassLoader.java:1026)
//at java.base/java.lang.ClassLoader.defineClass(ClassLoader.java:1103)
//at java.base/java.security.SecureClassLoader.defineClass(SecureClassLoader.java:182)
//at java.base/jdk.internal.loader.BuiltinClassLoader.defineClass(BuiltinClassLoader.java:821)
//at java.base/jdk.internal.loader.BuiltinClassLoader.findClassInModuleOrNull(BuiltinClassLoader.java:741)
//at java.base/jdk.internal.loader.BuiltinClassLoader.loadClassOrNull(BuiltinClassLoader.java:665)
//at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:639)
//at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
//at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:528)
//at oops/basic.finalmethodex.main(finalmethodex.java:18)
