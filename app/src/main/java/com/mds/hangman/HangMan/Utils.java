package com.mds.hangman.HangMan;

import java.util.Random;

public class Utils {

    private static final Random rand = new Random();
    private static final String[] words = {"uvpawpyjzlk", "lbaypc", "lyhtaonpu"
            ,"uvpahcpylk", "ljyvcpk", "lahyvajvk", "jpthufk", "lrhbxoayhl", "fapjpazhsl", "uvpzzptl"
            ,"fyhupkyvhyael", "uvpajpm", "uvpahbajbsm", "hsbtyvm", "uvpahkubvm", "fyvsn", "lzbvoullyn"
            ,"yhapbn", "ulchlo", "fyvazpo", "ylwllrlzbvo", "fapuhtbo", "uvpajlqup", "uvpabapazup"
            ,"uvpajlzylaup", "uvpahapcup", "uvpahsvzp", "jpyaltvzp", "uvpahylap", "flrjvq", "shuybvq"
            ,"whukpr", "vvyhnuhr", "uvpapalwtvj", "lsihayvmtvj", "lbnhlssvj", "ljulkpjupvj"
            ,"abuvjvj", "aulpsj", "ljuhyhlsj", "tvvyzzhsj", "uvpahgpspcpj", "ljulylmtbjypj"
            ,"laalyhnpj", "lahsvjvoj", "flutpoj", "abvrjloj", "uhtyphoj", "fuvtlylj", "aultlj"
            ,"fyvnlahj", "azfshahj", "shbzhj", "lkhjzhj", "uvvayhj", "lnhpyyhj", "ylaulwyhj"
            ,"lskuhj", "lahkpkuhj", "uvpahssljuhj", "unphwthj", "uvpahyipshj", "yvahsbjshj"
            ,"hpylalmhj", "zzhwfi", "ylojabi", "yhsnybi", "alssbi", "alnkbi", "alrjbi", "lsiibi"
            ,"auhpsspyi", "ojuhyi", "alrjhyi", "lsaavi", "zbuvi", "ylkulsi", "nupkllsi", "ylkkhsi"
            ,"sphtrjhsi", "kyhvirjhsi", "fnvsvpi", "shuvpajlypkpi", "apmluli", "ybvpcholi", "yhnnli"
            ,"tvvykli", "ylrhli", "sshilzhi", "lbjliyhi", "huhuhi", "uvvsshi", "ljuhshi", "hpylajhi"
            ,"kubvynrjhi", "luvirjhi", "yvslojhi", "sbmdh", "lylowzvtah", "aultozpuvazh", "fsitlzzh"
            ,"uvpahupzzhzzh", "wllszh", "klthozh", "nupkuljzh", "lsjpayh", "aultlnuhyyh", "jpaltoapyh"
            ,"lybajlapojyh", "fyhyapiyh", "uvpahtpevywwh", "shcvywwh", "epkulwwh", "aulyhwwh"
            ,"lkvoahj", "lkvuh", "uvpahtpuh", "yvojuh", "fnvshuh", "hpzloazlhuh", "uhpipowth"
            ,"uvpapith", "fapbnpith", "tbpuptbsh", "uvpahjvssh", "toapyvnsh", "ayvwyph", "hkulnh"
            ,"aultlzpaylckh", "lybaulckh", "kljuhckh", "uvpawvkh", "uvpahyptkh", "aultazbqkh"
            ,"zzlykkh", "uvpajpkkh", "uvpahawhkh", "zzlyajh", "uvpahjpmpkpjh", "aubvjjh", "aulkpjjh"
            ,"fyvzzljjh", "uvpahylsljjh", "ftlkhjh", "ajhyazih", "uvpawyvzih", "labsvzih", "awbyih"
            ,"ultvkih", "uvpahpclyiih", "ljpvc", "kubvz", "shpyvaba", "aultbjvk", "fsajhel"
            ,"lsnuh", "slnuh", "spclk", "fyljvyn", "fuhwtvj", "sluuhoj", "ylaaptzuhya", "ylcpljly"
            ,"falpeuh", "ljulylmylaup", "ajpsmuvj", "lsihj", "uvpahuptbssp", "fapubayvwwv", "ltlyael"
            ,"lspzzpt", "oanulyaz", "nupcpk", "fsmylaabi", "aluhsw", "kuhszp", "fspthm", "ljpcylz"
            ,"lsjzbt", "lwpjly", "tvawtfz", "luvltvz", "uvpahjpmpunht", "fapcpapzulz", "uvpajhyaah"
            ,"yvahyluln", "zjpazpahaz", "fyvajlypk", "lzuljps", "fyhkuvjlz", "auhcylz", "kulnls"
            ,"shuylaup", "shuylael", "azuphnh", "uvwhld", "fasbjpmmpk", "nupallt", "nupzzlsi"
            ,"zkyhdva", "uvpzulael", "uvpzzlywtvj", "uvpawfyjul", "ylowpj", "uvpajhyaibz", "uvpapkkh"
            ,"ltvjylcv", "fapshuvzylw", "fuvtyho", "hyilg", "tzpjpapyj", "uvpzzlzzvw", "klyaho"
            ,"aultlnhnul", "uvpzzlmvyw", "nupozpd", "ulrjpoj", "nupauphw", "lcpzulwel", "uvpajbyazlk"
            ,"lzhlzpk", "nupyaz", "zbpuln", "fapshly", "lapzvwwv", "ylkkhs", "nupoavu", "lzpywybz"
            ,"lvozlzyvo", "ozhtz", "uvpapazylwbz", "fnvsvojfzw", "uvpajhly", "uvpahzylcuvj"
            ,"aibvk", "zzlupzbi", "uvpzultpk", "ylaaht", "sbmylkuvd", "ljuhyhlwwh", "fapchj"
            ,"kphymh", "aultlnhybvjul", "azhli", "lybzzlyw", "tlsivyw", "uvpazlbx", "yldva"
            ,"ulojapr", "ajhwtvj", "lnulsshoj", "uvpahyazuvtlk", "dvsmylcv", "uvpazlnnbz", "alruhsi"
            ,"lybapuybm", "azvtsh", "lnhayvoz", "fyhzzljlu", "aultayhwh", "flsshc", "uvpahyazbssp"
            ,"alihowsh", "ljpmmv", "uvvuylamh", "aultlapjel", "lsipzpcup", "uvpajbkvyw", "ljuhupm"
            ,"kyhli", "upzbvj", "ssliyvvk", "lybaept", "ylfhs", "vpkbh", "vlkpc", "uvpzpclsla"
            ,"oauvt", "auhybhazly", "yphwzlk", "zzlyaz", "uvpahyipc", "fswwbz", "lbnuva", "kyvjly"
            ,"ylazpnly", "uvpahapzlo", "yvyyl", "ljuhylsva", "kvoalt", "fyyvd", "zzlupwwho", "ulwwho"
            ,"uvpahgpshly", "ajlqiv", "fapybjlz", "ftlul", "zzluzbvpjzuvj", "uvpajh", "kuhttvj", "lypzlk"
            ,"alunht", "ylawhoj", "uvpapbaup", "yhssvk", "aultahlya", "fswpasbt", "uvpahbapz"
            ,"ljulpylwel", "aultlnhuht", "uylaahw", "tvknupr", "uvpabapazibz", "uvpajlslz", "fjulbxlym"
            ,"lswthel", "uvpajhmzpahz", "ayvzly", "ljybvz", "uvpahupazlk", "ljuhyvunp", "lybsphm"
            ,"lapupmup", "ljulnpsslaup", "ajlmylw", "uvpahaptps", "faylcvw", "vuhjsvc", "ylazhzpk"
            ,"fasbjhm", "oashlo", "oashld", "dvkpd", "sphalk", "uvpajbkup", "fyazptloj", "fyhuvpajpk"
            ,"aultayhwlk", "zlzzhsn", "zylzbvya", "zyvzzpjz", "uvpzzlywel", "lsaahi", "uvpavtl"
            ,"uvpahsbtpz", "ylgpshbxl", "ozpsnul", "kyvdzzhw", "zpzfshuh", "jpnvs", "uvpzzptylw"
            ,"aultlcvywtp", "aultvt", "uphawhj", "uvpajlypk", "uvpozhm", "shazfyj", "mlpsli", "ylnupm"
            ,"uybahz", "lsnhl", "ljuhazpk", "lswtla", "kyhdly", "ybvuvo", "lzptvyw", "lchyn"
            ,"uvpzuhwel", "uvpzbmuvj", "kylowloz", "aultuvypcul", "alyjlz", "nupuaonps", "aultlclpojh"
            ,"uvpahwbjjv", "uvpajlsmly", "fapuylal", "nupylwzpod", "lupojht", "lybzhlya", "uphaubvt"
            ,"lsipzzvwtp", "lybabm", "apypwz", "zaonbvoa", "ljpclk", "nupuyvt", "fylazft", "ljulzih"
            ,"uvpahajlwel", "uvpzpc", "ylitbu", "ksvozlyoa", "lnklsdvur", "fkltly", "uhpjpnht"
            ,"uhpjpzfow", "uvpzzhw", "lsazhj", "auhyfa", "uvpzbssp", "shapnpk", "uhljv", "aultlybzhlt"
            ,"luvaz", "aultozpubw", "apypwz", "auhojylt", "aultyhn", "ljulspz", "shylubm", "kvvsi"
            ,"sshialrzhi", "aylzlk", "ljulpjz", "uhtljpsvw", "ylkybt", "uvpzbmmpk", "lsihayvmtvj"
            ,"wpozkulpym", "wpozuvpwthoj", "fhkoaypi", "ylcspz", "zhtazpyoj", "dvyyvz", "aultllynh"
            ,"ftvuvyazh", "zjpazbvjh", "ljulylmmpk", "zzljjbz", "ylapydlwfa", "uvpahjpmpzzhsj"
            ,"lubayvmzpt", "ylaupd", "nupywz", "flruvt", "utbabh", "dvyyvtva", "uvpapunvjly", "ulldali"
            ,"ylaonbhs", "lybzhlsw", "ulkyhn", "ylnuhyaz", "ulykspoj", "uhtvd", "ylnubo", "azlcyho"
            ,"kuhizbo", "lcpapzvw", "ljulkpmuvj", "ybviyho", "tvkllym", "alowvyw", "svyauvj", "uphyi"
            ,"dvkupd", "lalslk", "zzlslypd", "ljhlw", "jpuvyajlsl", "lchdvyjpt", "uvpahjpubttvj"
            ,"yldvsm", "ylaonbhk", "uvpahtyvmzuhya", "kuhzbvoa", "shunpz", "klykubo", "lsaahi"
            ,"lnuhyv", "owhyn", "lybnpm", "aonpsubz", "ajlqvyw", "ylpyyhi", "uvpajlssvj", "lzhihahk"
            ,"alryhtylwbz", "thlyk", "tvkzpd", "zjpahtloaht", "aulyybj", "lnhasvc", "lsggbw"
            ,"azlyvm", "aultlahaz", "nuvyd", "yldzuh", "fapshuvpahu", "ylwhwsshd", "lnhzzlt"
            ,"uvpawljly", "ullbx", "auhowlsl", "uhpawfnl", "uhpjpzbt", "uhtbo", "sshiavvm", "unpzlk"
            ,"ylpmpswth", "ylzhyl", "fapcpahsly", "ryhtkuhs", "yloahmkuhyn", "lahjpmpaylj", "uvyajlsl"
            ,"kyhviflr", "zzljvyw", "tyhsh", "ylrhaylkub", "uhtylwbz", "ylojhla", "lybajpw"
            ,"uvpzzpt", "sbmpabhli", "fyaubvj", "uvpahylwv", "laalzzhj", "luvowvyjpt", "jpahtvabh"
            ,"asbzly", "zblsjbu", "ylaspm", "ryvdalu", "jpmmhya", "ylalthyhw", "aluylaup", "tlazfz"
            ,"yvahclsl", "lnhbnuhs", "ullyjz", "mslzybvf", "nupuyhd", "ylitlt", "lylowz", "kpthyfw"
            ,"lzylcpub", "ylkpwz", "fnvsvuojla", "lnkpyi", "luvgv", "shivsn", "jpuhapa", "kyhbnfkvi"
            ,"tzpuhojlt", "ylzhs", "uvpajubm", "epyaht", "ljuhazpzly", "zzloj", "lupyhtibz"
            ,"yldvw", "fyvtlt", "avivy", "uvpahupnhtp", "apbjypj", "uhtnuho", "nupyllupnul", "wvarzlk"
            ,"ylabwtvj", "yvazpzuhya", "evyle", "lyhdkyho", "flruvk", "fapjpyajlsl"};

    private static StringBuilder guessedLetters = new StringBuilder();
    private static StringBuilder guessedWord = new StringBuilder();
    private static int randomNumber;
    private static int remainingAttempts;
    private static int totalRemainingAttempts;
    private static int stagedAttempts;
    private static final int stagedAttemptsFactor = 6;


    // ----------> For  both the Game's Logic & UI <----------
    public static int getRemainingAttempts() {
        return remainingAttempts;
    }

    public static int getStagedAttempts() {
        return stagedAttempts;
    }

    public static boolean hasWonTheGame() {
        return Crypt.decrypt(words[randomNumber]).equalsIgnoreCase(guessedWord.toString());
    }

    private static void generateRandomNumberAndAttempts() {
        randomNumber = rand.nextInt(words.length);
        remainingAttempts = words[randomNumber].length()/2 + 1;
        totalRemainingAttempts = remainingAttempts;
        stagedAttempts = Math.round((float) ((totalRemainingAttempts - remainingAttempts) / totalRemainingAttempts) * stagedAttemptsFactor);
    }

    public static String generate_DashedWord_And_GuessedWord() {
        StringBuilder dashedWord = new StringBuilder();

        for (int i = 0; i < Crypt.decrypt(words[randomNumber]).length(); i++) {
            char currentLetter = Crypt.decrypt(words[randomNumber]).toUpperCase().charAt(i);
            if (guessedLetters.toString().contains(String.valueOf(currentLetter))) {
                dashedWord.append(currentLetter);
                guessedWord.append(currentLetter);
            }
            else {
                dashedWord.append("_");
            }
            dashedWord.append(" ");
        }
        return dashedWord.toString();
    }

    public static String generateGuessedLetters() {
        StringBuilder guessedLettersTemp = new StringBuilder();

        for (int i = 0; i < guessedLetters.length(); i++) {
            guessedLettersTemp.append(guessedLetters.toString().charAt(i));

            if (i != guessedLetters.length() - 1) {
                guessedLettersTemp.append(", ");
            }
        }
        return guessedLettersTemp.toString();
    }

    public static String performOperation(String newChar) {
        String returnValue = "Good Guess!";
        // Reset The GuessedWord
        guessedWord = new StringBuilder();

        // If the letter is already used, dismiss it
        if (Utils.guessedLetters.toString().contains(newChar)) {
            returnValue = "Already Guessed " + newChar;
        } else {
            // Add it to guessed Letters
            guessedLetters.append(newChar);

            // If its a wrong guess, decrement attempts
            if (!Crypt.decrypt(words[randomNumber]).toUpperCase().contains(newChar)) {
                remainingAttempts--;
                stagedAttempts = Math.round(((float) (totalRemainingAttempts - remainingAttempts) / totalRemainingAttempts) * stagedAttemptsFactor);
                returnValue = "Wrong Guess!";
            }
        }

        return returnValue;
    }

    public static String getSecretWord() {
        return Crypt.decrypt(words[randomNumber]);
    }

    public static void resetTheGame() {
        generateRandomNumberAndAttempts();
        guessedLetters = new StringBuilder();
        guessedWord = new StringBuilder();
    }


}
