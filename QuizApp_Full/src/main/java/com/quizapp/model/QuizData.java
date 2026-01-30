package com.quizapp.model;

import java.util.*;

public class QuizData {

    private static final List<User> users = new ArrayList<>();

    static {
        users.add(new User("admin", "admin"));
    }

    public static User findUser(String username) {
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username)) return u;
        }
        return null;
    }

    public static void addUser(User u) {
        users.add(u);
    }

    private static final List<Question> EASY = new ArrayList<>();
    private static final List<Question> MEDIUM = new ArrayList<>();
    private static final List<Question> HARD = new ArrayList<>();

    static {
        EASY.add(new Question("What is 1 + 1?", Arrays.asList("2","3","0","4"), 0));
        EASY.add(new Question("What is 2 + 1?", Arrays.asList("3","4","1","5"), 0));
        EASY.add(new Question("What is 3 + 1?", Arrays.asList("4","5","2","6"), 0));
        EASY.add(new Question("What is 4 + 1?", Arrays.asList("5","6","3","7"), 0));
        EASY.add(new Question("What is 5 + 1?", Arrays.asList("6","7","4","8"), 0));
        EASY.add(new Question("What is 6 + 1?", Arrays.asList("7","8","5","9"), 0));
        EASY.add(new Question("What is 7 + 1?", Arrays.asList("8","9","6","10"), 0));
        EASY.add(new Question("What is 8 + 1?", Arrays.asList("9","10","7","11"), 0));
        EASY.add(new Question("What is 9 + 1?", Arrays.asList("10","11","8","12"), 0));
        EASY.add(new Question("What is 10 + 1?", Arrays.asList("11","12","9","13"), 0));
        EASY.add(new Question("What is 11 + 1?", Arrays.asList("12","13","10","14"), 0));
        EASY.add(new Question("What is 12 + 1?", Arrays.asList("13","14","11","15"), 0));
        EASY.add(new Question("What is 13 + 1?", Arrays.asList("14","15","12","16"), 0));
        EASY.add(new Question("What is 14 + 1?", Arrays.asList("15","16","13","17"), 0));
        EASY.add(new Question("What is 15 + 1?", Arrays.asList("16","17","14","18"), 0));
        EASY.add(new Question("What is 16 + 1?", Arrays.asList("17","18","15","19"), 0));
        EASY.add(new Question("What is 17 + 1?", Arrays.asList("18","19","16","20"), 0));
        EASY.add(new Question("What is 18 + 1?", Arrays.asList("19","20","17","21"), 0));
        EASY.add(new Question("What is 19 + 1?", Arrays.asList("20","21","18","22"), 0));
        EASY.add(new Question("What is 20 + 1?", Arrays.asList("21","22","19","23"), 0));
        EASY.add(new Question("What is 21 + 1?", Arrays.asList("22","23","20","24"), 0));
        EASY.add(new Question("What is 22 + 1?", Arrays.asList("23","24","21","25"), 0));
        EASY.add(new Question("What is 23 + 1?", Arrays.asList("24","25","22","26"), 0));
        EASY.add(new Question("What is 24 + 1?", Arrays.asList("25","26","23","27"), 0));
        EASY.add(new Question("What is 25 + 1?", Arrays.asList("26","27","24","28"), 0));
        EASY.add(new Question("What is 26 + 1?", Arrays.asList("27","28","25","29"), 0));
        EASY.add(new Question("What is 27 + 1?", Arrays.asList("28","29","26","30"), 0));
        EASY.add(new Question("What is 28 + 1?", Arrays.asList("29","30","27","31"), 0));
        EASY.add(new Question("What is 29 + 1?", Arrays.asList("30","31","28","32"), 0));
        EASY.add(new Question("What is 30 + 1?", Arrays.asList("31","32","29","33"), 0));
        EASY.add(new Question("What is 31 + 1?", Arrays.asList("32","33","30","34"), 0));
        EASY.add(new Question("What is 32 + 1?", Arrays.asList("33","34","31","35"), 0));
        EASY.add(new Question("What is 33 + 1?", Arrays.asList("34","35","32","36"), 0));
        EASY.add(new Question("What is 34 + 1?", Arrays.asList("35","36","33","37"), 0));
        EASY.add(new Question("What is 35 + 1?", Arrays.asList("36","37","34","38"), 0));
        EASY.add(new Question("What is 36 + 1?", Arrays.asList("37","38","35","39"), 0));
        EASY.add(new Question("What is 37 + 1?", Arrays.asList("38","39","36","40"), 0));
        EASY.add(new Question("What is 38 + 1?", Arrays.asList("39","40","37","41"), 0));
        EASY.add(new Question("What is 39 + 1?", Arrays.asList("40","41","38","42"), 0));
        EASY.add(new Question("What is 40 + 1?", Arrays.asList("41","42","39","43"), 0));
        EASY.add(new Question("What is 41 + 1?", Arrays.asList("42","43","40","44"), 0));
        EASY.add(new Question("What is 42 + 1?", Arrays.asList("43","44","41","45"), 0));
        EASY.add(new Question("What is 43 + 1?", Arrays.asList("44","45","42","46"), 0));
        EASY.add(new Question("What is 44 + 1?", Arrays.asList("45","46","43","47"), 0));
        EASY.add(new Question("What is 45 + 1?", Arrays.asList("46","47","44","48"), 0));
        EASY.add(new Question("What is 46 + 1?", Arrays.asList("47","48","45","49"), 0));
        EASY.add(new Question("What is 47 + 1?", Arrays.asList("48","49","46","50"), 0));
        EASY.add(new Question("What is 48 + 1?", Arrays.asList("49","50","47","51"), 0));
        EASY.add(new Question("What is 49 + 1?", Arrays.asList("50","51","48","52"), 0));
        EASY.add(new Question("What is 50 + 1?", Arrays.asList("51","52","49","53"), 0));
        MEDIUM.add(new Question("What is 51 * 2?", Arrays.asList("102","103","101","105"), 0));
        MEDIUM.add(new Question("What is 52 * 2?", Arrays.asList("104","105","103","107"), 0));
        MEDIUM.add(new Question("What is 53 * 2?", Arrays.asList("106","107","105","109"), 0));
        MEDIUM.add(new Question("What is 54 * 2?", Arrays.asList("108","109","107","111"), 0));
        MEDIUM.add(new Question("What is 55 * 2?", Arrays.asList("110","111","109","113"), 0));
        MEDIUM.add(new Question("What is 56 * 2?", Arrays.asList("112","113","111","115"), 0));
        MEDIUM.add(new Question("What is 57 * 2?", Arrays.asList("114","115","113","117"), 0));
        MEDIUM.add(new Question("What is 58 * 2?", Arrays.asList("116","117","115","119"), 0));
        MEDIUM.add(new Question("What is 59 * 2?", Arrays.asList("118","119","117","121"), 0));
        MEDIUM.add(new Question("What is 60 * 2?", Arrays.asList("120","121","119","123"), 0));
        MEDIUM.add(new Question("What is 61 * 2?", Arrays.asList("122","123","121","125"), 0));
        MEDIUM.add(new Question("What is 62 * 2?", Arrays.asList("124","125","123","127"), 0));
        MEDIUM.add(new Question("What is 63 * 2?", Arrays.asList("126","127","125","129"), 0));
        MEDIUM.add(new Question("What is 64 * 2?", Arrays.asList("128","129","127","131"), 0));
        MEDIUM.add(new Question("What is 65 * 2?", Arrays.asList("130","131","129","133"), 0));
        MEDIUM.add(new Question("What is 66 * 2?", Arrays.asList("132","133","131","135"), 0));
        MEDIUM.add(new Question("What is 67 * 2?", Arrays.asList("134","135","133","137"), 0));
        MEDIUM.add(new Question("What is 68 * 2?", Arrays.asList("136","137","135","139"), 0));
        MEDIUM.add(new Question("What is 69 * 2?", Arrays.asList("138","139","137","141"), 0));
        MEDIUM.add(new Question("What is 70 * 2?", Arrays.asList("140","141","139","143"), 0));
        MEDIUM.add(new Question("What is 71 * 2?", Arrays.asList("142","143","141","145"), 0));
        MEDIUM.add(new Question("What is 72 * 2?", Arrays.asList("144","145","143","147"), 0));
        MEDIUM.add(new Question("What is 73 * 2?", Arrays.asList("146","147","145","149"), 0));
        MEDIUM.add(new Question("What is 74 * 2?", Arrays.asList("148","149","147","151"), 0));
        MEDIUM.add(new Question("What is 75 * 2?", Arrays.asList("150","151","149","153"), 0));
        MEDIUM.add(new Question("What is 76 * 2?", Arrays.asList("152","153","151","155"), 0));
        MEDIUM.add(new Question("What is 77 * 2?", Arrays.asList("154","155","153","157"), 0));
        MEDIUM.add(new Question("What is 78 * 2?", Arrays.asList("156","157","155","159"), 0));
        MEDIUM.add(new Question("What is 79 * 2?", Arrays.asList("158","159","157","161"), 0));
        MEDIUM.add(new Question("What is 80 * 2?", Arrays.asList("160","161","159","163"), 0));
        MEDIUM.add(new Question("What is 81 * 2?", Arrays.asList("162","163","161","165"), 0));
        MEDIUM.add(new Question("What is 82 * 2?", Arrays.asList("164","165","163","167"), 0));
        MEDIUM.add(new Question("What is 83 * 2?", Arrays.asList("166","167","165","169"), 0));
        MEDIUM.add(new Question("What is 84 * 2?", Arrays.asList("168","169","167","171"), 0));
        MEDIUM.add(new Question("What is 85 * 2?", Arrays.asList("170","171","169","173"), 0));
        MEDIUM.add(new Question("What is 86 * 2?", Arrays.asList("172","173","171","175"), 0));
        MEDIUM.add(new Question("What is 87 * 2?", Arrays.asList("174","175","173","177"), 0));
        MEDIUM.add(new Question("What is 88 * 2?", Arrays.asList("176","177","175","179"), 0));
        MEDIUM.add(new Question("What is 89 * 2?", Arrays.asList("178","179","177","181"), 0));
        MEDIUM.add(new Question("What is 90 * 2?", Arrays.asList("180","181","179","183"), 0));
        MEDIUM.add(new Question("What is 91 * 2?", Arrays.asList("182","183","181","185"), 0));
        MEDIUM.add(new Question("What is 92 * 2?", Arrays.asList("184","185","183","187"), 0));
        MEDIUM.add(new Question("What is 93 * 2?", Arrays.asList("186","187","185","189"), 0));
        MEDIUM.add(new Question("What is 94 * 2?", Arrays.asList("188","189","187","191"), 0));
        MEDIUM.add(new Question("What is 95 * 2?", Arrays.asList("190","191","189","193"), 0));
        MEDIUM.add(new Question("What is 96 * 2?", Arrays.asList("192","193","191","195"), 0));
        MEDIUM.add(new Question("What is 97 * 2?", Arrays.asList("194","195","193","197"), 0));
        MEDIUM.add(new Question("What is 98 * 2?", Arrays.asList("196","197","195","199"), 0));
        MEDIUM.add(new Question("What is 99 * 2?", Arrays.asList("198","199","197","201"), 0));
        MEDIUM.add(new Question("What is 100 * 2?", Arrays.asList("200","201","199","203"), 0));
        HARD.add(new Question("What is 101 squared?", Arrays.asList("10201","10202","10200","10204"), 0));
        HARD.add(new Question("What is 102 squared?", Arrays.asList("10404","10405","10403","10407"), 0));
        HARD.add(new Question("What is 103 squared?", Arrays.asList("10609","10610","10608","10612"), 0));
        HARD.add(new Question("What is 104 squared?", Arrays.asList("10816","10817","10815","10819"), 0));
        HARD.add(new Question("What is 105 squared?", Arrays.asList("11025","11026","11024","11028"), 0));
        HARD.add(new Question("What is 106 squared?", Arrays.asList("11236","11237","11235","11239"), 0));
        HARD.add(new Question("What is 107 squared?", Arrays.asList("11449","11450","11448","11452"), 0));
        HARD.add(new Question("What is 108 squared?", Arrays.asList("11664","11665","11663","11667"), 0));
        HARD.add(new Question("What is 109 squared?", Arrays.asList("11881","11882","11880","11884"), 0));
        HARD.add(new Question("What is 110 squared?", Arrays.asList("12100","12101","12099","12103"), 0));
        HARD.add(new Question("What is 111 squared?", Arrays.asList("12321","12322","12320","12324"), 0));
        HARD.add(new Question("What is 112 squared?", Arrays.asList("12544","12545","12543","12547"), 0));
        HARD.add(new Question("What is 113 squared?", Arrays.asList("12769","12770","12768","12772"), 0));
        HARD.add(new Question("What is 114 squared?", Arrays.asList("12996","12997","12995","12999"), 0));
        HARD.add(new Question("What is 115 squared?", Arrays.asList("13225","13226","13224","13228"), 0));
        HARD.add(new Question("What is 116 squared?", Arrays.asList("13456","13457","13455","13459"), 0));
        HARD.add(new Question("What is 117 squared?", Arrays.asList("13689","13690","13688","13692"), 0));
        HARD.add(new Question("What is 118 squared?", Arrays.asList("13924","13925","13923","13927"), 0));
        HARD.add(new Question("What is 119 squared?", Arrays.asList("14161","14162","14160","14164"), 0));
        HARD.add(new Question("What is 120 squared?", Arrays.asList("14400","14401","14399","14403"), 0));
        HARD.add(new Question("What is 121 squared?", Arrays.asList("14641","14642","14640","14644"), 0));
        HARD.add(new Question("What is 122 squared?", Arrays.asList("14884","14885","14883","14887"), 0));
        HARD.add(new Question("What is 123 squared?", Arrays.asList("15129","15130","15128","15132"), 0));
        HARD.add(new Question("What is 124 squared?", Arrays.asList("15376","15377","15375","15379"), 0));
        HARD.add(new Question("What is 125 squared?", Arrays.asList("15625","15626","15624","15628"), 0));
        HARD.add(new Question("What is 126 squared?", Arrays.asList("15876","15877","15875","15879"), 0));
        HARD.add(new Question("What is 127 squared?", Arrays.asList("16129","16130","16128","16132"), 0));
        HARD.add(new Question("What is 128 squared?", Arrays.asList("16384","16385","16383","16387"), 0));
        HARD.add(new Question("What is 129 squared?", Arrays.asList("16641","16642","16640","16644"), 0));
        HARD.add(new Question("What is 130 squared?", Arrays.asList("16900","16901","16899","16903"), 0));
        HARD.add(new Question("What is 131 squared?", Arrays.asList("17161","17162","17160","17164"), 0));
        HARD.add(new Question("What is 132 squared?", Arrays.asList("17424","17425","17423","17427"), 0));
        HARD.add(new Question("What is 133 squared?", Arrays.asList("17689","17690","17688","17692"), 0));
        HARD.add(new Question("What is 134 squared?", Arrays.asList("17956","17957","17955","17959"), 0));
        HARD.add(new Question("What is 135 squared?", Arrays.asList("18225","18226","18224","18228"), 0));
        HARD.add(new Question("What is 136 squared?", Arrays.asList("18496","18497","18495","18499"), 0));
        HARD.add(new Question("What is 137 squared?", Arrays.asList("18769","18770","18768","18772"), 0));
        HARD.add(new Question("What is 138 squared?", Arrays.asList("19044","19045","19043","19047"), 0));
        HARD.add(new Question("What is 139 squared?", Arrays.asList("19321","19322","19320","19324"), 0));
        HARD.add(new Question("What is 140 squared?", Arrays.asList("19600","19601","19599","19603"), 0));
        HARD.add(new Question("What is 141 squared?", Arrays.asList("19881","19882","19880","19884"), 0));
        HARD.add(new Question("What is 142 squared?", Arrays.asList("20164","20165","20163","20167"), 0));
        HARD.add(new Question("What is 143 squared?", Arrays.asList("20449","20450","20448","20452"), 0));
        HARD.add(new Question("What is 144 squared?", Arrays.asList("20736","20737","20735","20739"), 0));
        HARD.add(new Question("What is 145 squared?", Arrays.asList("21025","21026","21024","21028"), 0));
        HARD.add(new Question("What is 146 squared?", Arrays.asList("21316","21317","21315","21319"), 0));
        HARD.add(new Question("What is 147 squared?", Arrays.asList("21609","21610","21608","21612"), 0));
        HARD.add(new Question("What is 148 squared?", Arrays.asList("21904","21905","21903","21907"), 0));
        HARD.add(new Question("What is 149 squared?", Arrays.asList("22201","22202","22200","22204"), 0));
        HARD.add(new Question("What is 150 squared?", Arrays.asList("22500","22501","22499","22503"), 0));
    }

    public enum Difficulty { EASY, MEDIUM, HARD }

    public static List<Question> getRandomQuestions(Difficulty difficulty, int count) {
        List<Question> pool;
        switch (difficulty) {
            case MEDIUM: pool = new ArrayList<>(MEDIUM); break;
            case HARD: pool = new ArrayList<>(HARD); break;
            default: pool = new ArrayList<>(EASY); break;
        }
        Collections.shuffle(pool);
        if (count >= pool.size()) return pool;
        return pool.subList(0, count);
    }
}
