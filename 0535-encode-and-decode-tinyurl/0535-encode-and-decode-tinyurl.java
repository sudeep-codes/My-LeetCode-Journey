public class Codec {
    private static final String BASE="http://tinyurl.com/";
    private static final String ALPHABET="0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final int CODE_LEN = 6;
    private final Map<String, String> urlToCode=new HashMap<>();
    private final Map<String, String> codeToUrl=new HashMap<>();
    private final Random random=new Random();

    // Encodes a URL to a shortened URL.
    public String encode(String longUrl) {
        if(urlToCode.containsKey(longUrl)){
            return BASE + urlToCode.get(longUrl);
        }
        String  code;
        do{
            code=generateCode();
        } while(codeToUrl.containsKey(code));
        urlToCode.put(longUrl, code);
        codeToUrl.put(code,longUrl);
        return BASE+code;
    }

    // Decodes a shortened URL to its original URL.
    public String decode(String shortUrl) {
        String code=shortUrl.substring(shortUrl.lastIndexOf('/')+1);
        return codeToUrl.get(code);
    }

    private String generateCode(){
        StringBuilder sb=new StringBuilder(CODE_LEN);
        for(int i=0; i<CODE_LEN;i++){
            sb.append(ALPHABET.charAt(random.nextInt(ALPHABET.length())));
        }
        return sb.toString();
    }
}

// Your Codec object will be instantiated and called as such:
// Codec codec = new Codec();
// codec.decode(codec.encode(url));