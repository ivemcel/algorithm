/**
 * @Author: ivem
 * @Date: 2021/12/20 19:37
 * @Description: TODO
 */
public class LeetCode14 {

    public static String longestCommonPrefix(String[] strs) {
        if(strs.length == 0) return "";
        String s = strs[0];
        for(String str : strs){
            while(!str.startsWith(s)){
                s=s.substring(0, s.length()-1);
            }
        }
        return s;
    }

    public static void main(String[] args) {

        String[] strs = {"strsin","aipost","strshz","aiget"};
        LeetCode14.longestCommonPrefix(strs);
    }
}
