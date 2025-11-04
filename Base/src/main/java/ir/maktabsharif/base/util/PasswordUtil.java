package ir.maktabsharif.base.util;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class PasswordUtil {

    public static String hashPass(String password){
        return BCrypt.withDefaults().hashToString(12,password.toCharArray());
    }
    public static boolean verifyPass(String planPass,String dbPass){
        return BCrypt.verifyer().verify(planPass.toCharArray(),dbPass.toCharArray()).verified;
    }

}
