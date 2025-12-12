public class QuestionBank {

    // ===== WORD WIZARD (Class 9 & 10 only) =====
    // [classIndex][subjectIndex][wordIndex][0=word,1=clue]
    // classIndex: 0 = Class 9, 1 = Class 10

    public static String[][][][] wordWizardData = {

            // ---------------- Class 9 ----------------
            {
                    // Maths
                    {
                            {"algebra", "Math using symbols and letters."},
                            {"theorem", "Statement proven using facts."},
                            {"fraction", "Represents part of a whole."},
                            {"equation", "Balanced mathematical statement."},
                            {"variable", "Symbol that can change value."}
                    },
                    // English
                    {
                            {"grammar", "Rules of sentence structure."},
                            {"synonym", "Word with same meaning."},
                            {"pronoun", "Word replacing a noun."},
                            {"adjective", "Describes a noun."},
                            {"comprehension", "Understanding a passage."}
                    },
                    // Science
                    {
                            {"electricity", "Energy from moving electrons."},
                            {"atom", "Smallest unit of matter."},
                            {"photosynthesis", "Plants make food using sunlight."},
                            {"force", "Push or pull on an object."},
                            {"evaporation", "Liquid changes to gas."}
                    },
                    // Social
                    {
                            {"democracy", "Government by the people."},
                            {"constitution", "Rules of a nation."},
                            {"geography", "Study of Earth & landforms."},
                            {"culture", "Beliefs and traditions of society."},
                            {"economy", "System of money & trade."}
                    },
                    // GK
                    {
                            {"continent", "Large landmass on Earth."},
                            {"planet", "Body revolving around a star."},
                            {"currency", "Money used in a country."},
                            {"festival", "Special celebration day."},
                            {"capital", "Main city of a country/state."}
                    }
            },

            // ---------------- Class 10 ----------------
            {
                    // Maths
                    {
                            {"matrix", "Rectangular arrangement of numbers."},
                            {"calculus", "Math of change and motion."},
                            {"polynomial", "Expression with multiple terms."},
                            {"geometry", "Study of shapes & spaces."},
                            {"trigonometry", "Angles & triangles study."}
                    },
                    // English
                    {
                            {"drama", "Story performed by actors."},
                            {"prose", "Normal form of writing."},
                            {"dialogue", "Conversation in a story."},
                            {"literature", "Written creative works."},
                            {"poetry", "Writing with rhythm & emotion."}
                    },
                    // Science
                    {
                            {"electron", "Negatively charged particle."},
                            {"gravity", "Force pulling objects to Earth."},
                            {"acid", "Substance with pH < 7."},
                            {"evolution", "Process of species change."},
                            {"fusion", "Joining atomic nuclei releasing energy."}
                    },
                    // Social
                    {
                            {"justice", "Fair treatment under law."},
                            {"citizen", "Legal member of a country."},
                            {"law", "Rules enforced by government."},
                            {"history", "Study of past events."},
                            {"revolution", "Major change in a system."}
                    },
                    // GK
                    {
                            {"technology", "Science applied to solve problems."},
                            {"internet", "Network connecting all computers."},
                            {"astronomy", "Study of space & stars."},
                            {"biology", "Study of living things."},
                            {"chemistry", "Study of substances & reactions."}
                    }
            }
    };

    // ===== SMART SHOT — MCQ (5 Subjects × 5 Q each × Class 9 & 10) =====

    public static String[][][] smartShotClass9 = {
            // Maths
            {
                    {"Square root of 64?", "6", "7", "8", "9", "3"},
                    {"Value of π?", "3.14", "2.71", "3.5", "4", "1"},
                    {"LCM of 6 & 8?", "12", "18", "24", "36", "3"},
                    {"15% of 200?", "25", "30", "35", "20", "2"},
                    {"Solve: 3²?", "6", "9", "12", "15", "2"}
            },
            // English
            {
                    {"Opposite of 'brave'?", "coward", "timid","strong","great","1"},
                    {"'Quick' synonym?", "fast","slow","lazy","weak","1"},
                    {"Noun example?", "run","happy","table","quickly","3"},
                    {"Pronoun?", "dog","he","table","drive","2"},
                    {"Adjective?", "blue","jump","quickly","write","1"}
            },
            // Science (Mixed)
            {
                    {"Unit of force?", "Newton", "Joule","Watt","Pascal","1"},
                    {"Gas for breathing?", "Oxygen","CO₂","Nitrogen","Hydrogen","1"},
                    {"Food making in plants?", "Respiration","Photosynthesis","Digestion","Fusion","2"},
                    {"State change liquid→gas?", "Freezing","Evaporation","Melting","Condensation","2"},
                    {"Blood pump organ?", "Brain","Heart","Kidney","Lungs","2"}
            },
            // Social
            {
                    {"Capital of India?", "Delhi","Mumbai","Kolkata","Pune","1"},
                    {"Democracy means?", "People rule","One ruler","Rich rule","None","1"},
                    {"Taj Mahal location?", "Agra","Delhi","Hyderabad","Mumbai","1"},
                    {"Festival of lights?", "Holi","Diwali","Eid","Christmas","2"},
                    {"Currency of India?", "Rupee","Dollar","Euro","Yen","1"}
            },
            // GK
            {
                    {"Fastest animal?", "Cheetah","Tiger","Horse","Lion","1"},
                    {"Largest ocean?", "Pacific","Indian","Arctic","Atlantic","1"},
                    {"National bird of India?", "Peacock","Eagle","Pigeon","Crow","1"},
                    {"Tallest mountain?", "Everest","K2","Kanchenjunga","Makalu","1"},
                    {"Where is pyramid?", "Egypt","India","China","Japan","1"}
            }
    };

    public static String[][][] smartShotClass10 = {
            // Maths
            {
                    {"sin(90°)?", "1","0","0.5","2","1"},
                    {"Derivative of x²?", "2x","x","x²","0","1"},
                    {"HCF of 18 & 24?", "6","3","12","9","1"},
                    {"Solve: 10³?", "100","1000","10000","10","2"},
                    {"Area of circle?", "πr²","2πr","πd","4πr²","1"}
            },
            // English
            {
                    {"Plural of child?", "childs","children","childes","childrens","2"},
                    {"Synonym of 'big'?", "tiny","huge","thin","weak","2"},
                    {"Verb example?", "run","table","happy","blue","1"},
                    {"Opposite of 'honest'?", "lying","tall","thin","slow","1"},
                    {"Article?", "run","a","blue","quick","2"}
            },
            // Science
            {
                    {"Cell is?", "Smallest unit","Largest unit","Gas","Metal","1"},
                    {"pH < 7?", "Neutral","Basic","Acidic","Metallic","3"},
                    {"Source of solar energy?", "Sun","Moon","Wind","Land","1"},
                    {"Blood red pigment?", "Hemoglobin","Chlorophyll","Melanin","Vitamin","1"},
                    {"DNA controls?", "Traits","Breathing","Speed","Sleep","1"}
            },
            // Social
            {
                    {"Father of India?", "Gandhi","Patel","Bose","Nehru","1"},
                    {"Largest democracy?", "India","USA","China","Russia","1"},
                    {"Rights given by?", "Constitution","Weather","Sports","Games","1"},
                    {"World war count?", "2","3","1","4","1"},
                    {"Capital of Karnataka?", "Bengaluru","Chennai","Pune","Delhi","1"}
            },
            // GK
            {
                    {"Fastest bird?", "Falcon","Eagle","Ostrich","Crow","1"},
                    {"Inventor of bulb?", "Edison","Newton","Tesla","Einstein","1"},
                    {"Largest planet?", "Jupiter","Earth","Mars","Venus","1"},
                    {"India Republic Day?", "26 Jan","15 Aug","2 Oct","1 May","1"},
                    {"Olympic symbol has?", "5 rings","3 rings","6 rings","4 rings","1"}
            }
    };

    // ===== Solvesphere (Math, 5Q each) =====
    public static String[][] math9 = {
            {"area of a triangle with base 10cm and height 5cm = ?", "25"},
            {"distance between the points (1,2) and (4,6) = ?", "5"},
            {"Square of 7?", "49"},
            {"all the angles of a triangle add up to ?", "180"},
            {"a right angled triangle has a side of 4cm and other side of 3 cm find the length of the hypotenuse of the triangle ?", "5"}
    };

    public static String[][] math10 = {
            {"sin 0°?", "0"},
            {"cos 90°?", "0"},
            {"√196?", "14"},
            {"number of integers between 100 and 200 which are divisible by 9?", "11"},
            {"2x+y=168,y+32=100 find x", "50"}
    };

    // ===== Logic Ladder (10 puzzles) =====
    public static String[][] logic = {
            {"2,4,8,16,?","32"},
            {"Odd one: Apple Banana Tomato Grape","Tomato"},
            {"Catches: 2 cats=2 mice/2 min, 100 cats =?","2"},
            {"3,6,9,?","12"},
            {"Monday comes after?","Sunday"},
            {"Largest: Elephant/Ant/Cat/Dog","Elephant"},
            {"Sun rises in?","East"},
            {"Liquid rock is called?","Magma"},
            {"Water freezes at?","0"},
            {"Opposite of up?","down"}
    };

    // ===== Typing Text =====
    public static String typingText =
            "Programming improves logical thinking and problem solving ability.";

    // ===== Coding Game MCQs =====
    // Format: {question, op1, op2, op3, op4, correct}
    public static String[][] codingJava = {
            {"File extension of Java?", ".java", ".py", ".c", ".class", "1"},
            {"Entry point method?", "start()", "main()", "run()", "execute()", "2"},
            {"OOP stands for?", "Object Oriented Programming", "Open Operation Process", "Overload Output Processing", "None", "1"},
            {"Keyword to create object?", "new", "make", "obj", "create", "1"},
            {"Superclass of all classes?", "String", "Object", "Class", "Main", "2"},
            {"Terminate statement?", ".", ":", ";", ",", "3"},
            {"Java is?", "Interpreter", "Compiled & Interpreted", "Only compiled", "None", "2"},
            {"Loop?", "stop", "for", "quit", "end", "2"},
            {"Boolean values?", "true/false", "yes/no", "1/10", "0/1 only", "1"},
            {"Keyword for inheritance?", "extends", "inherits", "uses", "apply", "1"}
    };

    public static String[][] codingC = {
            {"File extension of C?", ".c",".java",".py",".txt","1"},
            {"Standard Input header?","stdio.h","conio.h","math.h","stdlib.h","1"},
            {"main returns type?","int","void","char","float","1"},
            {"Array index starts at?","0","1","-1","2","1"},
            {"Loop keyword?","repeat","circle","for","jump","3"},
            {"Symbol to end lines?",";",":",".",",","1"},
            {"Print function?","print()","printf()","cout","System.out","2"},
            {"Address operator?","$","&","*","@","2"},
            {"Pointer symbol?","*","#","%","$","1"},
            {"Preprocessor symbol?","#","@","&","$","1"}
    };

    public static String[][] codingPython = {
            {"Extension?",".py",".java",".c",".exe","1"},
            {"Function keyword?","func","def","method","call","2"},
            {"Variable type?","dynamic","static","constant","none","1"},
            {"Print function?","print()","printf()","echo()","cout","1"},
            {"Which is list?","[]","{}","()","<>","1"},
            {"Conditional keyword?","if","cond","case","switch","1"},
            {"String literal?","\" \"","''","both","none","3"},
            {"Comment symbol?","#","//","/* */","--","1"},
            {"Loop?","for","repeat","loop","iterate","1"},
            {"Python is?","Interpreted","Compiled","Both","None","1"}
    };
}

