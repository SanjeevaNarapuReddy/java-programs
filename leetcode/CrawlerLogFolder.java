package leetcode;

public class CrawlerLogFolder {

    static int minOperation(String[] logs){

            int len = logs.length;
            int c = 0;

            for(int i = 0; i < len; i++){
                if(logs[i] != "../" && logs[i] != "./"){
                    c++;
                }

                if(logs[i] == "../"){
                    c--;
                }
            }

            return c < 0 ? 0 : c;
    }
    public static void main(String[] args){
        //String[] logs = {"d1/","d2/","../","d21/","./"};
        //String[] logs = {"d1/","../","../","../"};
        String[] logs = {"d1/","d2/","./","d3/","../","d31/"};

        int result = minOperation(logs);
        System.out.println(result);
    }
}
