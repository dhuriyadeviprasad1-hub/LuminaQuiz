package com.allenhouse.luminaquiz

/**
 * A simple object to store our quiz questions locally.
 * No complex databases used, making it easy to explain in your viva.
 */
object QuestionBank {

    // Function to get questions based on the selected category
    fun getQuestions(category: String): List<Question> {

        val questions = when (category) {
            "General Knowledge" -> getGKQuestions()
            "Science" -> getScienceQuestions()
            "Sports" -> getSportsQuestions()
            "Technology" -> getTechQuestions()
            else -> getGKQuestions()
        }

        return questions.shuffled().take(5)
    }

    private fun getGKQuestions(): List<Question> {
        return listOf(
            Question(1, "Which is the largest country in the world by area?", "Russia", "Canada", "China", "USA", 1),
            Question(2, "What is the capital of Australia?", "Sydney", "Melbourne", "Canberra", "Perth", 3),
            Question(3, "Which ocean is the largest?", "Atlantic", "Indian", "Pacific", "Arctic", 3),
            Question(4, "Who wrote 'Romeo and Juliet'?", "Charles Dickens", "William Shakespeare", "Mark Twain", "Leo Tolstoy", 2),
            Question(5, "Which continent is known as the Dark Continent?", "Asia", "Africa", "Europe", "South America", 2),
            Question(6, "What is the capital of Japan?", "Tokyo", "Osaka", "Kyoto", "Nagoya", 1),
            Question(7, "Which desert is the largest hot desert in the world?", "Gobi", "Sahara", "Kalahari", "Arabian", 2),
            Question(8, "How many states are there in India?", "28", "29", "30", "31", 1),
            Question(9, "Who discovered America?", "Columbus", "Magellan", "Cook", "Vasco da Gama", 1),
            Question(10, "What is the national animal of India?", "Tiger", "Lion", "Elephant", "Leopard", 1),

            Question(11, "Which country is known as the Land of the Rising Sun?", "China", "Japan", "Thailand", "South Korea", 2),
            Question(12, "Which is the smallest continent?", "Europe", "Australia", "Antarctica", "South America", 2),
            Question(13, "Who was the first man on the Moon?", "Buzz Aldrin", "Neil Armstrong", "Yuri Gagarin", "Michael Collins", 2),
            Question(14, "Which is the longest river in the world?", "Amazon", "Yangtze", "Nile", "Mississippi", 3),
            Question(15, "Which country gifted the Statue of Liberty to the USA?", "France", "Germany", "Italy", "England", 1),
            Question(16, "What is the capital of Canada?", "Toronto", "Ottawa", "Vancouver", "Montreal", 2),
            Question(17, "Which planet is known as the Red Planet?", "Earth", "Mars", "Jupiter", "Venus", 2),
            Question(18, "How many continents are there?", "5", "6", "7", "8", 3),
            Question(19, "Which is the tallest mountain in the world?", "K2", "Kanchenjunga", "Everest", "Makalu", 3),
            Question(20, "Who invented the telephone?", "Edison", "Tesla", "Bell", "Newton", 3),

            Question(21, "Which country has the largest population?", "India", "China", "USA", "Indonesia", 1),
            Question(22, "What is the capital of Italy?", "Rome", "Venice", "Milan", "Naples", 1),
            Question(23, "Which metal is liquid at room temperature?", "Mercury", "Silver", "Gold", "Copper", 1),
            Question(24, "Who painted the Mona Lisa?", "Van Gogh", "Picasso", "Da Vinci", "Michelangelo", 3),
            Question(25, "Which is the largest island in the world?", "Greenland", "Madagascar", "Borneo", "New Guinea", 1),
            Question(26, "What is the currency of the United Kingdom?", "Euro", "Dollar", "Pound Sterling", "Franc", 3),
            Question(27, "Which country is famous for the pyramids?", "Mexico", "Peru", "Egypt", "Turkey", 3),
            Question(28, "What is the capital of Germany?", "Munich", "Frankfurt", "Berlin", "Hamburg", 3),
            Question(29, "Which is the largest mammal?", "Elephant", "Blue Whale", "Giraffe", "Rhino", 2),
            Question(30, "Who was the first President of India?", "Nehru", "Rajendra Prasad", "Ambedkar", "Gandhi", 2),

            Question(31, "Which country is known as the Land of Thousand Lakes?", "Norway", "Finland", "Sweden", "Iceland", 2),
            Question(32, "What is the capital of Brazil?", "Rio de Janeiro", "São Paulo", "Brasília", "Salvador", 3), Question(33, "Which sea separates Europe and Africa?", "Red Sea", "Mediterranean Sea", "Black Sea", "Arabian Sea", 2),
            Question(34, "Who wrote the famous novel '1984'?", "George Orwell", "J.K. Rowling", "Ernest Hemingway", "Jane Austen", 1),
            Question(35, "Which country is home to the Great Barrier Reef?", "New Zealand", "Australia", "Indonesia", "Philippines", 2),

            Question(36, "Which is the world's largest rainforest?", "Congo Rainforest", "Daintree Rainforest", "Amazon Rainforest", "Sundarbans", 3),
            Question(37, "What is the capital of South Korea?", "Busan", "Incheon", "Daegu", "Seoul", 4),
            Question(38, "Which famous tower is located in Paris?", "Leaning Tower", "Eiffel Tower", "CN Tower", "Tokyo Tower", 2),
            Question(39, "Which country is known for the ancient city of Petra?", "Jordan", "Egypt", "Turkey", "Iran", 1),
            Question(40, "Which is the largest peninsula in the world?", "Indian Peninsula", "Arabian Peninsula", "Iberian Peninsula", "Scandinavian Peninsula", 2),

            Question(41, "Who was the first woman to win a Nobel Prize?", "Marie Curie", "Mother Teresa", "Rosalind Franklin", "Jane Goodall", 1),
            Question(42, "What is the capital of Argentina?", "Buenos Aires", "Cordoba", "Rosario", "Mendoza", 1),
            Question(43, "Which country is famous for tulips and windmills?", "Belgium", "Denmark", "Netherlands", "Switzerland", 3),
            Question(44, "Which is the deepest ocean in the world?", "Atlantic Ocean", "Indian Ocean", "Pacific Ocean", "Arctic Ocean", 3),
            Question(45, "What is the official language of Brazil?", "Spanish", "Portuguese", "French", "English", 2),

            Question(46, "Which famous wall was built in China?", "Berlin Wall", "Great Wall of China", "Hadrian's Wall", "Western Wall", 2),
            Question(47, "Which country is called the Land of the Midnight Sun?", "Finland", "Canada", "Norway", "Russia", 3),
            Question(48, "What is the capital of Egypt?", "Alexandria", "Cairo", "Giza", "Luxor", 2),
            Question(49, "Which is the largest volcano on Earth?", "Mount Fuji", "Mount Etna", "Mauna Loa", "Krakatoa", 3),
            Question(50, "Which famous canal connects the Mediterranean Sea and the Red Sea?", "Panama Canal", "Suez Canal", "Kiel Canal", "Corinth Canal", 2)

        )
    }

    private fun getScienceQuestions(): List<Question> {
        return listOf(
            Question(1, "What is the chemical symbol for Water?", "O2", "CO2", "H2O", "HO2", 3),
            Question(2, "Which gas do plants absorb from the atmosphere?", "Oxygen", "Carbon Dioxide", "Nitrogen", "Hydrogen", 2),
            Question(3, "How many bones are there in an adult human body?", "206", "208", "210", "212", 1),
            Question(4, "What is the powerhouse of the cell?", "Nucleus", "Ribosome", "Mitochondria", "Cytoplasm", 3),
            Question(5, "What is the boiling point of water at sea level?", "90°C", "100°C", "110°C", "120°C", 2),

            Question(6, "Which planet is known as the Blue Planet?", "Mars", "Earth", "Venus", "Mercury", 2),
            Question(7, "What is the nearest star to Earth?", "Sirius", "Polaris", "The Sun", "Alpha Centauri", 3),
            Question(8, "What is the human body's largest organ?", "Heart", "Brain", "Liver", "Skin", 4),
            Question(9, "Which vitamin is produced when skin is exposed to sunlight?", "Vitamin A", "Vitamin B", "Vitamin C", "Vitamin D", 4),
            Question(10, "What is the chemical symbol for Gold?", "Ag", "Au", "Gd", "Go", 2),

            Question(11, "Which blood group is known as the universal donor?", "A", "B", "AB", "O Negative", 4),
            Question(12, "What force keeps planets in orbit around the Sun?", "Magnetism", "Gravity", "Friction", "Pressure", 2),
            Question(13, "What is the hardest natural substance on Earth?", "Iron", "Diamond", "Quartz", "Gold", 2),
            Question(14, "Which gas is most abundant in Earth's atmosphere?", "Oxygen", "Carbon Dioxide", "Nitrogen", "Hydrogen", 3),
            Question(15, "Which part of the plant conducts photosynthesis?", "Root", "Stem", "Flower", "Leaf", 4),

            Question(16, "What is the speed of light in vacuum approximately?", "300,000 km/s", "150,000 km/s", "30,000 km/s", "3,000 km/s", 1),
            Question(17, "Which scientist proposed the theory of relativity?", "Newton", "Einstein", "Galileo", "Tesla", 2),
            Question(18, "What is the pH value of pure water?", "5", "6", "7", "8", 3),
            Question(19, "Which organ purifies blood in the human body?", "Heart", "Kidneys", "Lungs", "Stomach", 2),
            Question(20, "What is the smallest unit of matter?", "Cell", "Molecule", "Atom", "Electron", 3),

            Question(21, "Which planet has the most moons?", "Earth", "Mars", "Saturn", "Venus", 3),
            Question(22, "What type of energy is stored in food?", "Kinetic", "Chemical", "Solar", "Thermal", 2),
            Question(23, "Which instrument is used to measure temperature?", "Barometer", "Thermometer", "Ammeter", "Hygrometer", 2),
            Question(24, "What is the study of living organisms called?", "Geology", "Astronomy", "Biology", "Ecology", 3),
            Question(25, "Which gas is released during photosynthesis?", "Nitrogen", "Carbon Dioxide", "Oxygen", "Hydrogen", 3),

            Question(26, "What is the SI unit of force?", "Joule", "Newton", "Watt", "Pascal", 2),
            Question(27, "Which part of the eye controls the amount of light entering?", "Cornea", "Retina", "Iris", "Lens", 3),
            Question(28, "What is the largest planet in our solar system?", "Earth", "Saturn", "Neptune", "Jupiter", 4),
            Question(29, "Which scientist discovered gravity after observing a falling apple?", "Galileo", "Einstein", "Newton", "Faraday", 3),
            Question(30, "What is the process by which water changes into vapor called?", "Condensation", "Evaporation", "Freezing", "Melting", 2),

            Question(31, "Which part of the human body contains the smallest bones?", "Hand", "Foot", "Ear", "Nose", 3),
            Question(32, "What is the chemical symbol for Sodium?", "So", "Sd", "Na", "S", 3),
            Question(33, "Which planet is closest to the Sun?", "Venus", "Earth", "Mercury", "Mars", 3),
            Question(34, "What is the primary source of energy for Earth?", "Moon", "Sun", "Wind", "Water", 2),
            Question(35, "Which gas is commonly known as laughing gas?", "Nitrogen", "Nitrous Oxide", "Carbon Monoxide", "Methane", 2),

            Question(36, "Which human blood cells help fight infections?", "Red Blood Cells", "Platelets", "White Blood Cells", "Plasma", 3),
            Question(37, "What is the SI unit of electrical current?", "Volt", "Ampere", "Ohm", "Watt", 2),
            Question(38, "Which organ in the human body produces insulin?", "Liver", "Pancreas", "Kidney", "Heart", 2),
            Question(39, "What is the chemical formula of common salt?", "NaCl", "KCl", "CaCO3", "HCl", 1),
            Question(40, "Which layer of Earth is made of molten rock?", "Crust", "Mantle", "Core", "Atmosphere", 2),

            Question(41, "Which scientist developed the laws of motion?", "Einstein", "Newton", "Galileo", "Faraday", 2),
            Question(42, "What is the largest organ inside the human body?", "Brain", "Heart", "Liver", "Lungs", 3),
            Question(43, "Which gas is used by humans for breathing?", "Nitrogen", "Oxygen", "Hydrogen", "Helium", 2),
            Question(44, "What is the study of earthquakes called?", "Meteorology", "Ecology", "Seismology", "Geology", 3),
            Question(45, "Which part of the plant absorbs water from the soil?", "Leaf", "Stem", "Flower", "Root", 4),

            Question(46, "What is the nearest planet to Earth?", "Mars", "Venus", "Jupiter", "Mercury", 2),
            Question(47, "Which metal is the best conductor of electricity?", "Copper", "Gold", "Silver", "Aluminum", 3),
            Question(48, "What is the process by which plants make food called?", "Respiration", "Photosynthesis", "Digestion", "Transpiration", 2),
            Question(49, "Which scientist invented the electric bulb?", "Nikola Tesla", "Thomas Edison", "Alexander Graham Bell", "Michael Faraday", 2),
            Question(50, "How many teeth does a healthy adult human typically have?", "28", "30", "32", "34", 3)
        )
    }

    private fun getSportsQuestions(): List<Question> {
        return listOf(
            Question(1, "Which sport is known as the 'Gentleman's Game'?", "Football", "Tennis", "Cricket", "Golf", 3),
            Question(2, "How many players are there in a standard Football team?", "9", "10", "11", "12", 3),
            Question(3, "Who is known as the 'Master Blaster' in Cricket?", "Dhoni", "Virat Kohli", "Sachin Tendulkar", "Sourav Ganguly", 3),
            Question(4, "In which sport would you perform a 'Slam Dunk'?", "Tennis", "Volleyball", "Basketball", "Rugby", 3),
            Question(5, "The Olympic Games are held every how many years?", "2", "3", "4", "5", 3),

            Question(6, "Which country won the FIFA World Cup 2022?", "France", "Argentina", "Brazil", "Germany", 2),
            Question(7, "How many players are there in a cricket team?", "9", "10", "11", "12", 3),
            Question(8, "Which sport uses a shuttlecock?", "Badminton", "Tennis", "Table Tennis", "Squash", 1),
            Question(9, "Who is known as the 'Flying Sikh' of India?", "Milkha Singh", "P.T. Usha", "Neeraj Chopra", "Kapil Dev", 1),
            Question(10, "Which country hosts the Wimbledon Championship?", "USA", "Australia", "France", "England", 4),

            Question(11, "How many rings are there in the Olympic symbol?", "4", "5", "6", "7", 2),
            Question(12, "Which sport is associated with the term 'Checkmate'?", "Ludo", "Chess", "Carrom", "Snooker", 2),
            Question(13, "Who has won the most Grand Slam titles in men's tennis?", "Roger Federer", "Rafael Nadal", "Novak Djokovic", "Andy Murray", 3),
            Question(14, "Which Indian athlete won a gold medal in javelin at the Tokyo Olympics?", "Neeraj Chopra", "Milkha Singh", "Bajrang Punia", "Ravi Kumar Dahiya", 1),
            Question(15, "What is the national sport of India according to common belief?", "Cricket", "Football", "Hockey", "Kabaddi", 3),

            Question(16, "Which country invented the game of Cricket?", "Australia", "India", "England", "South Africa", 3),
            Question(17, "How many points is a goal worth in Football (Soccer)?", "1", "2", "3", "5", 1),
            Question(18, "Which sport is played at the Roland Garros stadium?", "Football", "Tennis", "Basketball", "Golf", 2),
            Question(19, "What is the maximum score possible with one dart in darts?", "50", "60", "100", "180", 2),
            Question(20, "Which Indian cricketer is known as 'Captain Cool'?", "Virat Kohli", "Rohit Sharma", "MS Dhoni", "Yuvraj Singh", 3),

            Question(21, "In which sport is the term 'Birdie' used?", "Golf", "Cricket", "Hockey", "Baseball", 1),
            Question(22, "Which country won the Cricket World Cup 2011?", "Australia", "India", "England", "Sri Lanka", 2),
            Question(23, "How long is a marathon race approximately?", "32.2 km", "36.5 km", "42.195 km", "50 km", 3),
            Question(24, "Which sport is known as the 'King of Sports'?", "Cricket", "Football", "Tennis", "Basketball", 2),
            Question(25, "Who is widely known as the fastest man in the world?", "Carl Lewis", "Yohan Blake", "Usain Bolt", "Tyson Gay", 3),

            Question(26, "Which game is played on a court divided by a net and uses a yellow ball?", "Volleyball", "Tennis", "Basketball", "Handball", 2),
            Question(27, "How many players are on the court for one basketball team at a time?", "4", "5", "6", "7", 2),
            Question(28, "Which country has won the most FIFA World Cups?", "Germany", "Argentina", "Brazil", "Italy", 3),
            Question(29, "What color card indicates immediate dismissal in Football?", "Yellow", "Blue", "Green", "Red", 4),
            Question(30, "Which Indian sport originated in ancient India and became popular worldwide?", "Kabaddi", "Kho-Kho", "Polo", "Gilli Danda", 1),

            Question(31, "Which country hosted the 2016 Summer Olympics?", "China", "Brazil", "Japan", "Russia", 2),
            Question(32, "In cricket, how many runs are awarded for a boundary that reaches the rope without bouncing?", "4", "5", "6", "3", 1),
            Question(33, "Which sport is associated with the Ryder Cup?", "Tennis", "Cricket", "Golf", "Rugby", 3),
            Question(34, "Who is known as the 'King of Cricket'?", "MS Dhoni", "Virat Kohli", "Sachin Tendulkar", "Ricky Ponting", 3),
            Question(35, "Which country won the first Cricket World Cup in 1975?", "India", "Australia", "England", "West Indies", 4),

            Question(36, "How many players are there in a Kabaddi team on the field?", "5", "6", "7", "8", 3),
            Question(37, "Which sport uses the terms 'love', 'deuce', and 'ace'?", "Badminton", "Tennis", "Table Tennis", "Squash", 2),
            Question(38, "Who was the captain of India when it won the 2007 T20 World Cup?", "Virat Kohli", "Rahul Dravid", "MS Dhoni", "Yuvraj Singh", 3),
            Question(39, "Which country is famous for originating the martial art Karate?", "China", "Japan", "Thailand", "Korea", 2),
            Question(40, "What is the highest governing body of world football?", "UEFA", "AFC", "FIFA", "IOC", 3),

            Question(41, "Which Indian badminton player won a silver medal at the 2016 Olympics?", "Saina Nehwal", "P.V. Sindhu", "Jwala Gutta", "Ashwini Ponnappa", 2),
            Question(42, "How many overs does each team face in a T20 cricket match?", "10", "20", "30", "50", 2),
            Question(43, "Which sport is played at Augusta National Golf Club?", "Tennis", "Football", "Golf", "Cricket", 3),
            Question(44, "Who is known as the 'Black Pearl' of football?", "Diego Maradona", "Cristiano Ronaldo", "Pelé", "Lionel Messi", 3),
            Question(45, "Which country won the FIFA Women's World Cup 2023?", "England", "USA", "Spain", "Germany", 3),

            Question(46, "In which sport would you hear the term 'home run'?", "Baseball", "Basketball", "Rugby", "Hockey", 1),
            Question(47, "What is the national game of Bangladesh?", "Kabaddi", "Cricket", "Football", "Hockey", 1),
            Question(48, "Which Indian wrestler won a bronze medal at the Tokyo Olympics?", "Bajrang Punia", "Sushil Kumar", "Yogeshwar Dutt", "Ravi Kumar Dahiya", 1),
            Question(49, "How many holes are played in a standard round of golf?", "9", "12", "18", "24", 3),
            Question(50, "Which sport is known as the 'Sport of Kings'?", "Polo", "Horse Racing", "Golf", "Rugby", 2)
        )
    }

    private fun getTechQuestions(): List<Question> {
        return listOf(
            Question(1, "Who is the co-founder of Microsoft?", "Steve Jobs", "Bill Gates", "Mark Zuckerberg", "Jeff Bezos", 2),
            Question(2, "What does 'WWW' stand for?", "World Wide Web", "World Whole Web", "Web World Wide", "Wide World Web", 1),
            Question(3, "Which company developed the Android OS?", "Apple", "Microsoft", "Google", "Samsung", 3),
            Question(4, "What is the full form of RAM?", "Read Access Memory", "Random Access Memory", "Run Access Memory", "Real Access Memory", 2),
            Question(5, "Which language is primarily used for Android App development?", "Python", "Kotlin", "Swift", "Ruby", 2),

            Question(6, "What does CPU stand for?", "Central Processing Unit", "Computer Processing Unit", "Central Program Unit", "Control Processing Unit", 1),
            Question(7, "Which company created the iPhone?", "Samsung", "Google", "Apple", "Nokia", 3),
            Question(8, "What does ROM stand for?", "Read Only Memory", "Random Only Memory", "Read Open Memory", "Run Only Memory", 1),
            Question(9, "Which programming language is known for web page styling?", "Java", "CSS", "Python", "C++", 2),
            Question(10, "What is the brain of a computer?", "Monitor", "Keyboard", "CPU", "Mouse", 3),

            Question(11, "Which company owns YouTube?", "Meta", "Google", "Microsoft", "Amazon", 2),
            Question(12, "What does USB stand for?", "Universal Serial Bus", "United System Bus", "Universal System Board", "United Serial Board", 1),
            Question(13, "Which company developed Windows?", "Apple", "Google", "Microsoft", "IBM", 3),
            Question(14, "Which programming language is commonly used for data analysis?", "Python", "HTML", "CSS", "PHP", 1),
            Question(15, "What does Wi-Fi primarily provide?", "Printing", "Wireless Internet Access", "Storage", "Power Supply", 2),

            Question(16, "Which company developed the Java programming language?", "Sun Microsystems", "Microsoft", "Google", "Oracle", 1),
            Question(17, "What is the full form of HTML?", "Hyper Text Markup Language", "High Text Markup Language", "Hyper Transfer Markup Language", "Home Tool Markup Language", 1),
            Question(18, "Which storage device has no moving parts?", "Hard Disk Drive", "SSD", "DVD", "CD", 2),
            Question(19, "What does LAN stand for?", "Local Area Network", "Large Area Network", "Local Access Node", "Long Area Network", 1),
            Question(20, "Which company developed the Chrome browser?", "Mozilla", "Apple", "Google", "Microsoft", 3),

            Question(21, "What is the full form of AI?", "Automatic Intelligence", "Artificial Intelligence", "Advanced Internet", "Artificial Internet", 2),
            Question(22, "Which social media platform was founded by Mark Zuckerberg?", "Twitter", "Instagram", "Facebook", "LinkedIn", 3),
            Question(23, "What is used to identify a website on the internet?", "IP Address", "Domain Name", "Router", "Server", 2),
            Question(24, "Which of these is an operating system?", "Oracle", "Linux", "MySQL", "Chrome", 2),
            Question(25, "What does GPU stand for?", "Graphics Processing Unit", "General Processing Unit", "Graphic Program Utility", "Graphics Program Unit", 1),

            Question(26, "Which company manufactures the Galaxy smartphone series?", "Apple", "OnePlus", "Samsung", "Xiaomi", 3),
            Question(27, "What is the full form of URL?", "Uniform Resource Locator", "Universal Resource Link", "Uniform Reference Link", "Universal Reference Locator", 1),
            Question(28, "Which technology is used to connect wireless headphones to phones?", "Bluetooth", "Ethernet", "USB", "HDMI", 1),
            Question(29, "What does APK stand for in Android?", "Android Package Kit", "Application Program Kit", "Android Program Kernel", "Application Package Kernel", 1),
            Question(30, "Which company owns the Android operating system today?", "Microsoft", "Google", "Samsung", "Meta", 2),

            Question(31, "Which company developed the Windows operating system?", "Apple", "Google", "Microsoft", "IBM", 3),
            Question(32, "What does SSD stand for?", "Solid State Drive", "Secure Storage Device", "System Storage Disk", "Solid Storage Disk", 1),
            Question(33, "Which programming language is primarily used for iOS app development?", "Kotlin", "Swift", "Java", "Python", 2),
            Question(34, "What does HTTP stand for?", "Hyper Text Transfer Protocol", "High Transfer Text Protocol", "Hyper Transfer Text Program", "High Text Transfer Program", 1),
            Question(35, "Which company owns Instagram?", "Google", "Meta", "Microsoft", "Amazon", 2),

            Question(36, "What is the full form of PDF?", "Portable Document Format", "Personal Document File", "Portable Data File", "Program Document Format", 1),
            Question(37, "Which device is used to connect multiple computers in a network?", "Printer", "Scanner", "Switch", "Monitor", 3),
            Question(38, "What does VPN stand for?", "Virtual Private Network", "Verified Personal Network", "Virtual Public Network", "Verified Private Node", 1),
            Question(39, "Which company developed the Firefox browser?", "Google", "Apple", "Mozilla", "Microsoft", 3),
            Question(40, "What is the main purpose of an antivirus program?", "Increase internet speed", "Create documents", "Protect against malware", "Store files", 3),

            Question(41, "Which technology is commonly used for contactless payments?", "NFC", "VGA", "USB", "SATA", 1),
            Question(42, "What does SQL stand for?", "Structured Query Language", "Simple Query Language", "System Query Language", "Secure Query Language", 1),
            Question(43, "Which company developed the PlayStation gaming console?", "Nintendo", "Microsoft", "Sony", "Sega", 3),
            Question(44, "What is the full form of SMS?", "Short Message Service", "Simple Mail Service", "System Message Service", "Secure Message System", 1),
            Question(45, "Which programming language is commonly used for web interactivity?", "HTML", "CSS", "JavaScript", "SQL", 3),

            Question(46, "What does IoT stand for?", "Internet of Things", "Internet of Technology", "Integrated Online Technology", "Interface of Things", 1),
            Question(47, "Which company created the ChatGPT AI model?", "Google", "OpenAI", "Meta", "Microsoft", 2),
            Question(48, "What is the purpose of a firewall in computing?", "Increase screen brightness", "Protect a network from unauthorized access", "Improve sound quality", "Store backups", 2),
            Question(49, "Which file extension is commonly used for Android applications?", ".exe", ".apk", ".app", ".ios", 2),
            Question(50, "Which cloud storage service is developed by Google?", "OneDrive", "Dropbox", "iCloud", "Google Drive", 4)
        )
    }
}