package com.allenhouse.luminaquiz

/**
 * A simple object to store our quiz questions locally.
 * No complex databases used, making it easy to explain in your viva.
 */
object QuestionBank {

    // Function to get questions based on the selected category and count
    fun getQuestions(category: String, count: Int = 5): List<Question> {

        val questions = when (category) {
            "General Knowledge" -> getGKQuestions()
            "Science" -> getScienceQuestions()
            "Sports" -> getSportsQuestions()
            "Technology" -> getTechQuestions()
            "History" -> getHistoryQuestions()
            "Mathematics" -> getMathQuestions()
            "Anime & Gaming" -> getAnimeGamingQuestions()
            "Movies & Entertainment" -> getMoviesEntertainmentQuestions()
            else -> getGKQuestions()
        }

        return questions.shuffled().take(count)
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
            Question(50, "Which famous canal connects the Mediterranean Sea and the Red Sea?", "Panama Canal", "Suez Canal", "Kiel Canal", "Corinth Canal", 2),

            Question(51, "What is the capital of Spain?", "Barcelona", "Madrid", "Valencia", "Seville", 2),
            Question(52, "Which country is known as the Land of White Elephants?", "Thailand", "India", "Myanmar", "Sri Lanka", 1),
            Question(53, "Who is known as the Father of the Nation in India?", "Jawaharlal Nehru", "Subhas Chandra Bose", "Mahatma Gandhi", "Sardar Patel", 3),
            Question(54, "Which is the largest freshwater lake in the world by surface area?", "Lake Victoria", "Lake Superior", "Lake Baikal", "Caspian Sea", 2),
            Question(55, "What is the capital of New Zealand?", "Auckland", "Christchurch", "Hamilton", "Wellington", 4),

            Question(56, "Which country hosted the first modern Olympic Games?", "France", "Greece", "Italy", "Germany", 2),
            Question(57, "Which is the longest wall in the world?", "Berlin Wall", "Hadrian's Wall", "Great Wall of China", "Western Wall", 3),
            Question(58, "Who developed the theory of relativity?", "Isaac Newton", "Albert Einstein", "Galileo Galilei", "Nikola Tesla", 2),
            Question(59, "What is the capital of Russia?", "Saint Petersburg", "Kazan", "Moscow", "Sochi", 3),
            Question(60, "Which country is famous for the ancient ruins of Machu Picchu?", "Chile", "Peru", "Bolivia", "Argentina", 2),

            Question(61, "Which is the smallest country in the world?", "Monaco", "Malta", "Vatican City", "San Marino", 3),
            Question(62, "Who wrote 'The Odyssey'?", "Homer", "Socrates", "Plato", "Aristotle", 1),
            Question(63, "What is the capital of Turkey?", "Istanbul", "Ankara", "Izmir", "Bursa", 2),
            Question(64, "Which river flows through Egypt?", "Amazon", "Nile", "Danube", "Yangtze", 2),
            Question(65, "Which country is known for the maple leaf symbol?", "Canada", "USA", "Australia", "New Zealand", 1),

            Question(66, "Who was the first Prime Minister of India?", "Mahatma Gandhi", "Sardar Patel", "Jawaharlal Nehru", "Rajendra Prasad", 3),
            Question(67, "What is the capital of Switzerland?", "Geneva", "Zurich", "Basel", "Bern", 4),
            Question(68, "Which planet is the largest in our Solar System?", "Saturn", "Jupiter", "Neptune", "Earth", 2),
            Question(69, "Which country is famous for the Taj Mahal?", "Pakistan", "Bangladesh", "India", "Nepal", 3),
            Question(70, "What is the national flower of India?", "Rose", "Sunflower", "Lotus", "Jasmine", 3),

            Question(71, "Which country is known as the Land of Fire and Ice?", "Norway", "Iceland", "Greenland", "Sweden", 2),
            Question(72, "What is the capital of Norway?", "Bergen", "Trondheim", "Oslo", "Stavanger", 3),
            Question(73, "Who invented the light bulb?", "Thomas Edison", "Nikola Tesla", "Alexander Bell", "James Watt", 1),
            Question(74, "Which is the largest continent by area?", "Africa", "Europe", "North America", "Asia", 4),
            Question(75, "Which country is home to the kangaroo?", "South Africa", "Australia", "New Zealand", "Brazil", 2),

            Question(76, "What is the capital of Mexico?", "Monterrey", "Cancun", "Mexico City", "Guadalajara", 3),
            Question(77, "Which famous scientist discovered gravity?", "Galileo", "Newton", "Einstein", "Kepler", 2),
            Question(78, "Which country is known as the Pearl of the Indian Ocean?", "Maldives", "Sri Lanka", "Mauritius", "Seychelles", 2),
            Question(79, "What is the currency of Japan?", "Won", "Yuan", "Ringgit", "Yen", 4),
            Question(80, "Which mountain range separates Europe and Asia?", "Andes", "Alps", "Ural Mountains", "Rockies", 3),

            Question(81, "Who was the first person to travel into space?", "Neil Armstrong", "Yuri Gagarin", "Buzz Aldrin", "John Glenn", 2),
            Question(82, "What is the capital of Thailand?", "Phuket", "Chiang Mai", "Bangkok", "Pattaya", 3),
            Question(83, "Which is the largest bird in the world?", "Eagle", "Ostrich", "Emu", "Albatross", 2),
            Question(84, "Which country is famous for the landmark Christ the Redeemer?", "Argentina", "Chile", "Brazil", "Peru", 3),
            Question(85, "What is the national sport of Canada?", "Baseball", "Ice Hockey", "Basketball", "Rugby", 2),

            Question(86, "What is the capital of Saudi Arabia?", "Jeddah", "Mecca", "Riyadh", "Medina", 3),
            Question(87, "Which country is known as the Land of a Thousand Islands?", "Indonesia", "Philippines", "Japan", "Malaysia", 1),
            Question(88, "Who composed the famous Fifth Symphony?", "Mozart", "Beethoven", "Bach", "Chopin", 2),
            Question(89, "Which is the largest coral reef system in the world?", "Belize Barrier Reef", "Red Sea Reef", "Great Barrier Reef", "New Caledonia Reef", 3),
            Question(90, "What is the capital of Pakistan?", "Karachi", "Lahore", "Islamabad", "Peshawar", 3),

            Question(91, "Which country is famous for the ancient city of Athens?", "Italy", "Greece", "Turkey", "Cyprus", 2),
            Question(92, "What is the currency of China?", "Yen", "Won", "Baht", "Yuan", 4),
            Question(93, "Who was the first Emperor of Rome?", "Julius Caesar", "Augustus", "Nero", "Constantine", 2),
            Question(94, "Which is the largest gulf in the world?", "Gulf of Mexico", "Persian Gulf", "Gulf of Alaska", "Gulf of Guinea", 1),
            Question(95, "What is the capital of Indonesia?", "Bali", "Surabaya", "Bandung", "Jakarta", 4),

            Question(96, "Which country is known for the ancient monument Stonehenge?", "Ireland", "Scotland", "England", "Wales", 3),
            Question(97, "Who discovered penicillin?", "Alexander Fleming", "Louis Pasteur", "Edward Jenner", "Robert Koch", 1),
            Question(98, "Which is the world's largest bay?", "Bay of Bengal", "Hudson Bay", "Baffin Bay", "Bay of Biscay", 1),
            Question(99, "What is the capital of Sweden?", "Gothenburg", "Malmo", "Uppsala", "Stockholm", 4),
            Question(100, "Which country is known as the Land of the Thunder Dragon?", "Bhutan", "Nepal", "Mongolia", "Tibet", 1)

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
            Question(50, "How many teeth does a healthy adult human typically have?", "28", "30", "32", "34", 3),

            Question(51, "What is the chemical symbol for Iron?", "Ir", "Fe", "In", "Fi", 2),
            Question(52, "Which planet is known for its prominent rings?", "Mars", "Jupiter", "Saturn", "Neptune", 3),
            Question(53, "What is the SI unit of energy?", "Newton", "Joule", "Watt", "Pascal", 2),
            Question(54, "Which part of the human brain controls balance and coordination?", "Cerebrum", "Medulla", "Cerebellum", "Hypothalamus", 3),
            Question(55, "What is the largest artery in the human body?", "Pulmonary Artery", "Aorta", "Carotid Artery", "Femoral Artery", 2),

            Question(56, "Which gas is responsible for the greenhouse effect the most?", "Oxygen", "Nitrogen", "Carbon Dioxide", "Helium", 3),
            Question(57, "What is the chemical symbol for Potassium?", "Po", "Pt", "K", "P", 3),
            Question(58, "Which organelle contains the genetic material of a cell?", "Ribosome", "Mitochondria", "Nucleus", "Golgi Body", 3),
            Question(59, "What type of blood vessel carries blood away from the heart?", "Vein", "Capillary", "Artery", "Nerve", 3),
            Question(60, "Which planet is often called Earth's twin due to its similar size?", "Mars", "Venus", "Mercury", "Neptune", 2),

            Question(61, "What is the chemical symbol for Silver?", "Si", "Sv", "Ag", "Sl", 3),
            Question(62, "Which vitamin is essential for blood clotting?", "Vitamin A", "Vitamin C", "Vitamin D", "Vitamin K", 4),
            Question(63, "What is the outermost layer of the Earth called?", "Mantle", "Core", "Crust", "Lithosphere", 3),
            Question(64, "Which scientist discovered penicillin?", "Louis Pasteur", "Alexander Fleming", "Edward Jenner", "Robert Koch", 2),
            Question(65, "What is the main gas found in natural gas?", "Methane", "Propane", "Butane", "Hydrogen", 1),

            Question(66, "Which organ pumps blood throughout the human body?", "Liver", "Lungs", "Heart", "Kidneys", 3),
            Question(67, "What is the freezing point of water in Celsius?", "0°C", "10°C", "-10°C", "32°C", 1),
            Question(68, "Which part of the plant transports water from roots to leaves?", "Phloem", "Xylem", "Stomata", "Petiole", 2),
            Question(69, "Which planet is known as the Morning Star?", "Mars", "Venus", "Mercury", "Jupiter", 2),
            Question(70, "What is the chemical symbol for Calcium?", "Cl", "Ca", "Cm", "Cc", 2),

            Question(71, "Which human organ is primarily responsible for detoxifying chemicals?", "Heart", "Brain", "Liver", "Lungs", 3),
            Question(72, "What is the SI unit of power?", "Joule", "Newton", "Volt", "Watt", 4),
            Question(73, "Which gas do animals exhale during respiration?", "Nitrogen", "Carbon Dioxide", "Oxygen", "Hydrogen", 2),
            Question(74, "What is the center of an atom called?", "Electron", "Shell", "Nucleus", "Orbit", 3),
            Question(75, "Which scientist is known as the Father of Genetics?", "Darwin", "Mendel", "Pasteur", "Watson", 2),

            Question(76, "What is the largest moon of Jupiter?", "Europa", "Io", "Callisto", "Ganymede", 4),
            Question(77, "Which type of energy does a moving object possess?", "Potential Energy", "Chemical Energy", "Kinetic Energy", "Solar Energy", 3),
            Question(78, "What is the chemical symbol for Helium?", "He", "Hl", "Hu", "Hm", 1),
            Question(79, "Which part of the eye detects light?", "Lens", "Cornea", "Retina", "Iris", 3),
            Question(80, "Which layer of the atmosphere contains the ozone layer?", "Troposphere", "Stratosphere", "Mesosphere", "Thermosphere", 2),

            Question(81, "What is the largest bone in the human body?", "Tibia", "Femur", "Humerus", "Fibula", 2),
            Question(82, "Which scientist formulated the three laws of motion?", "Galileo", "Einstein", "Newton", "Faraday", 3),
            Question(83, "What is the chemical symbol for Zinc?", "Zi", "Zn", "Zc", "Zk", 2),
            Question(84, "Which planet is farthest from the Sun?", "Uranus", "Saturn", "Neptune", "Jupiter", 3),
            Question(85, "What is the process of cell division called?", "Diffusion", "Respiration", "Mitosis", "Fermentation", 3),

            Question(86, "Which blood cells are responsible for clotting?", "Red Blood Cells", "White Blood Cells", "Platelets", "Plasma", 3),
            Question(87, "What is the SI unit of frequency?", "Decibel", "Hertz", "Volt", "Tesla", 2),
            Question(88, "Which element has the chemical symbol O?", "Gold", "Osmium", "Oxygen", "Oxide", 3),
            Question(89, "Which organ helps humans breathe?", "Kidney", "Heart", "Liver", "Lungs", 4),
            Question(90, "What is the study of planets and stars called?", "Biology", "Chemistry", "Astronomy", "Ecology", 3),

            Question(91, "Which scientist proposed the heliocentric model of the Solar System?", "Newton", "Copernicus", "Kepler", "Galileo", 2),
            Question(92, "What is the chemical symbol for Copper?", "Cp", "Cu", "Co", "Cr", 2),
            Question(93, "Which force pulls objects toward the Earth?", "Magnetism", "Electricity", "Gravity", "Friction", 3),
            Question(94, "What is the largest planet's famous storm called?", "Red Spot", "Great Red Spot", "Jupiter Eye", "Storm Alpha", 2),
            Question(95, "Which organ stores bile in the human body?", "Pancreas", "Gallbladder", "Liver", "Kidney", 2),

            Question(96, "What is the basic unit of life?", "Atom", "Cell", "Molecule", "Tissue", 2),
            Question(97, "Which scientist discovered radioactivity?", "Marie Curie", "Henri Becquerel", "Rutherford", "Bohr", 2),
            Question(98, "What is the chemical symbol for Lead?", "Ld", "Le", "Pb", "Pl", 3),
            Question(99, "Which planet rotates on its side?", "Mars", "Saturn", "Uranus", "Mercury", 3),
            Question(100, "What is the branch of science that studies heredity?", "Ecology", "Genetics", "Botany", "Zoology", 2)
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
            Question(50, "Which sport is known as the 'Sport of Kings'?", "Polo", "Horse Racing", "Golf", "Rugby", 2),

            Question(51, "Which country hosted the FIFA World Cup 2018?", "Brazil", "Russia", "Qatar", "Germany", 2),
            Question(52, "Who is known as the 'God of Cricket'?", "Virat Kohli", "MS Dhoni", "Sachin Tendulkar", "Kapil Dev", 3),
            Question(53, "In which sport is the term 'Hat-trick' commonly used?", "Cricket", "Football", "Both Cricket and Football", "Basketball", 3),
            Question(54, "Which country won the FIFA World Cup 2014?", "Germany", "Argentina", "Brazil", "Spain", 1),
            Question(55, "How many players are there in a volleyball team on the court?", "5", "6", "7", "8", 2),

            Question(56, "Which Indian cricketer is known as the 'Hitman'?", "Virat Kohli", "Rohit Sharma", "Shikhar Dhawan", "KL Rahul", 2),
            Question(57, "What is the length of a cricket pitch?", "20 yards", "22 yards", "24 yards", "18 yards", 2),
            Question(58, "Which country won the ICC Cricket World Cup 2019?", "India", "Australia", "England", "New Zealand", 3),
            Question(59, "In which sport is the Stanley Cup awarded?", "Basketball", "Ice Hockey", "Baseball", "Rugby", 2),
            Question(60, "Which tennis tournament is played on grass courts?", "French Open", "US Open", "Australian Open", "Wimbledon", 4),

            Question(61, "Who won the FIFA World Cup 2010?", "Spain", "Germany", "Netherlands", "Brazil", 1),
            Question(62, "Which Indian boxer won a bronze medal at the London Olympics 2012?", "Mary Kom", "Lovlina Borgohain", "Nikhat Zareen", "Sarita Devi", 1),
            Question(63, "How many points is a try worth in Rugby Union?", "3", "5", "6", "7", 2),
            Question(64, "Which sport uses a pommel horse?", "Gymnastics", "Equestrian", "Wrestling", "Athletics", 1),
            Question(65, "Which country hosts the Australian Open?", "New Zealand", "Australia", "South Africa", "England", 2),

            Question(66, "Who captained India to victory in the 1983 Cricket World Cup?", "Sunil Gavaskar", "Kapil Dev", "MS Dhoni", "Mohinder Amarnath", 2),
            Question(67, "Which country won the first FIFA World Cup in 1930?", "Brazil", "Argentina", "Uruguay", "Italy", 3),
            Question(68, "What is the maximum break in snooker?", "147", "155", "180", "100", 1),
            Question(69, "Which sport is associated with the Davis Cup?", "Badminton", "Tennis", "Golf", "Cricket", 2),
            Question(70, "Who is known as the 'Sultan of Swing' in cricket?", "Wasim Akram", "Waqar Younis", "Imran Khan", "Shoaib Akhtar", 1),

            Question(71, "How many players are there in a baseball team?", "7", "8", "9", "10", 3),
            Question(72, "Which country won the ICC Champions Trophy 2017?", "India", "Pakistan", "England", "Australia", 2),
            Question(73, "Which sport is associated with the term 'Albatross'?", "Golf", "Cricket", "Tennis", "Baseball", 1),
            Question(74, "Who holds the record for the most Olympic gold medals?", "Usain Bolt", "Michael Phelps", "Carl Lewis", "Mark Spitz", 2),
            Question(75, "Which country hosted the 2020 Olympics (held in 2021)?", "China", "Japan", "South Korea", "Brazil", 2),

            Question(76, "What is the highest score possible in ten-pin bowling?", "200", "250", "300", "350", 3),
            Question(77, "Which Indian chess player became India's first Grandmaster?", "Viswanathan Anand", "Pentala Harikrishna", "D. Gukesh", "R. Praggnanandhaa", 1),
            Question(78, "Which sport uses the term 'Powerplay'?", "Cricket", "Football", "Basketball", "Rugby", 1),
            Question(79, "How many players are on a hockey team on the field?", "9", "10", "11", "12", 3),
            Question(80, "Which country won the Cricket World Cup 1999?", "Australia", "Pakistan", "South Africa", "England", 1),

            Question(81, "Who is known as the 'Rocket Man' of Indian athletics?", "Milkha Singh", "Neeraj Chopra", "Hima Das", "P.T. Usha", 1),
            Question(82, "Which Grand Slam tournament is played on clay courts?", "Wimbledon", "US Open", "French Open", "Australian Open", 3),
            Question(83, "Which country won the FIFA World Cup 2006?", "Italy", "France", "Germany", "Brazil", 1),
            Question(84, "In badminton, what is the maximum score needed to win a standard game?", "15", "21", "25", "30", 2),
            Question(85, "Which Indian cricketer is nicknamed 'The Wall'?", "Rahul Dravid", "Virender Sehwag", "VVS Laxman", "Anil Kumble", 1),

            Question(86, "What is the diameter of a basketball hoop in inches?", "16", "18", "20", "22", 2),
            Question(87, "Which country won the ICC Cricket World Cup 2003?", "India", "Australia", "England", "South Africa", 2),
            Question(88, "Who was the first Indian woman to win an Olympic medal?", "P.V. Sindhu", "Mary Kom", "Karnam Malleswari", "Saina Nehwal", 3),
            Question(89, "Which sport is associated with the Tour de France?", "Motor Racing", "Cycling", "Running", "Triathlon", 2),
            Question(90, "Which country has won the most Olympic medals overall?", "China", "Russia", "USA", "Germany", 3),

            Question(91, "What is the highest individual score in ODI cricket?", "264", "250", "237", "300", 1),
            Question(92, "Which Indian athlete is known as the 'Golden Boy' after winning Olympic gold in javelin?", "Milkha Singh", "Neeraj Chopra", "Hima Das", "Bajrang Punia", 2),
            Question(93, "How many players are there in a Kabaddi team including substitutes?", "10", "12", "14", "15", 2),
            Question(94, "Which country won the FIFA World Cup 1998?", "Brazil", "France", "Germany", "Italy", 2),
            Question(95, "Which sport uses the term 'Leg Before Wicket'?", "Football", "Cricket", "Baseball", "Hockey", 2),

            Question(96, "Who was the first captain of the Indian cricket team to win a World Cup?", "MS Dhoni", "Kapil Dev", "Sourav Ganguly", "Virat Kohli", 2),
            Question(97, "Which country hosted the 2022 FIFA World Cup?", "Russia", "Qatar", "UAE", "Saudi Arabia", 2),
            Question(98, "What is the maximum number of clubs allowed in a golfer's bag during a round?", "10", "12", "14", "16", 3),
            Question(99, "Which Indian badminton player became the first Indian to win a BWF World Championship gold medal?", "Saina Nehwal", "P.V. Sindhu", "Jwala Gutta", "Ashwini Ponnappa", 2),
            Question(100, "Which sport is known as the 'Fastest Game on Ice'?", "Curling", "Ice Hockey", "Figure Skating", "Speed Skating", 2)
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
            Question(50, "Which cloud storage service is developed by Google?", "OneDrive", "Dropbox", "iCloud", "Google Drive", 4),

            Question(51, "Which company developed the Windows Office suite?", "Google", "Apple", "Microsoft", "IBM", 3),
            Question(52, "What does HTTPS stand for?", "Hyper Text Transfer Protocol Secure", "High Transfer Text Protocol Secure", "Hyper Transfer Text Program Secure", "Hyper Tool Transfer Protocol Secure", 1),
            Question(53, "Which company manufactures the Surface laptop series?", "Dell", "Apple", "Microsoft", "HP", 3),
            Question(54, "What is the full form of BIOS?", "Basic Input Output System", "Binary Input Output System", "Basic Internal Operating System", "Binary Internal Operating System", 1),
            Question(55, "Which search engine is developed by Microsoft?", "Yahoo", "DuckDuckGo", "Bing", "Ask", 3),

            Question(56, "Which company created the Linux operating system kernel?", "Microsoft", "Linus Torvalds", "Google", "IBM", 2),
            Question(57, "What does DNS stand for?", "Domain Name System", "Data Network Service", "Digital Name Service", "Domain Network Server", 1),
            Question(58, "Which company owns LinkedIn?", "Google", "Meta", "Microsoft", "Oracle", 3),
            Question(59, "What is the primary function of a router?", "Print documents", "Store files", "Connect networks", "Scan images", 3),
            Question(60, "Which programming language is known for the slogan 'Write Once, Run Anywhere'?", "Python", "Java", "C#", "Swift", 2),

            Question(61, "What does GUI stand for?", "General User Interface", "Graphical User Interface", "Graphic Utility Interface", "General Utility Interface", 2),
            Question(62, "Which company developed the Safari web browser?", "Google", "Microsoft", "Mozilla", "Apple", 4),
            Question(63, "What is the binary value of decimal 1?", "0", "1", "10", "11", 2),
            Question(64, "Which company developed the Xbox gaming console?", "Sony", "Nintendo", "Microsoft", "Sega", 3),
            Question(65, "What is the full form of JPG?", "Joint Photographic Experts Group", "Java Photo Exchange Group", "Joint Picture Export Group", "Java Photographic Experts Group", 1),

            Question(66, "Which technology is used to determine a device's location using satellites?", "Wi-Fi", "Bluetooth", "GPS", "NFC", 3),
            Question(67, "What does ASCII stand for?", "American Standard Code for Information Interchange", "Advanced Standard Code for Internet Information", "American System Code for Internet Integration", "Advanced System Code for Information Interchange", 1),
            Question(68, "Which company developed the Git version control system?", "Google", "Microsoft", "Linus Torvalds", "Oracle", 3),
            Question(69, "What is the default port number for HTTP?", "21", "25", "80", "443", 3),
            Question(70, "Which device converts digital signals into analog signals for internet communication?", "Router", "Switch", "Modem", "Firewall", 3),

            Question(71, "What does API stand for?", "Application Programming Interface", "Application Process Integration", "Advanced Program Interface", "Automated Programming Integration", 1),
            Question(72, "Which company developed the React JavaScript library?", "Google", "Meta", "Microsoft", "Adobe", 2),
            Question(73, "Which data structure follows the Last In First Out principle?", "Queue", "Array", "Stack", "Tree", 3),
            Question(74, "What is the primary purpose of cloud computing?", "Local storage only", "Remote computing and storage", "Printing documents", "Hardware manufacturing", 2),
            Question(75, "Which company developed the TensorFlow machine learning framework?", "Meta", "OpenAI", "Google", "Microsoft", 3),

            Question(76, "What does SMTP stand for?", "Simple Mail Transfer Protocol", "Secure Mail Transfer Program", "System Mail Transfer Protocol", "Simple Message Transfer Program", 1),
            Question(77, "Which file extension is commonly associated with PDF documents?", ".doc", ".txt", ".pdf", ".ppt", 3),
            Question(78, "Which company manufactures Ryzen processors?", "Intel", "AMD", "NVIDIA", "Qualcomm", 2),
            Question(79, "What is the primary function of an operating system?", "Create hardware", "Manage computer resources", "Manufacture chips", "Browse websites", 2),
            Question(80, "Which technology is used in cryptocurrencies like Bitcoin?", "Cloud Computing", "Blockchain", "Virtual Reality", "Bluetooth", 2),

            Question(81, "What does OLED stand for?", "Organic Light Emitting Diode", "Optical Light Emitting Display", "Organic Light Electronic Device", "Optical Light Electronic Display", 1),
            Question(82, "Which company created the Macintosh computer?", "IBM", "Apple", "Microsoft", "Dell", 2),
            Question(83, "What is the full form of CAD in technology?", "Computer Aided Design", "Central Aided Development", "Computer Automated Data", "Central Automated Design", 1),
            Question(84, "Which company develops the Snapdragon processor series?", "Intel", "AMD", "Qualcomm", "NVIDIA", 3),
            Question(85, "Which protocol is primarily used for sending emails?", "FTP", "SMTP", "HTTP", "SSH", 2),

            Question(86, "What does FTP stand for?", "File Transfer Protocol", "Fast Transfer Program", "File Transit Program", "Fast Transit Protocol", 1),
            Question(87, "Which company developed the Unity game engine?", "Epic Games", "Valve", "Unity Technologies", "Ubisoft", 3),
            Question(88, "What is the smallest unit of digital information?", "Byte", "Bit", "Kilobyte", "Megabyte", 2),
            Question(89, "Which company created the Unreal Engine?", "Valve", "Epic Games", "Unity Technologies", "Electronic Arts", 2),
            Question(90, "What is the common name for malicious software?", "Firmware", "Shareware", "Malware", "Middleware", 3),

            Question(91, "Which company developed the Windows Edge browser?", "Google", "Mozilla", "Apple", "Microsoft", 4),
            Question(92, "What does CAPTCHA help prevent?", "Battery drain", "Automated bot activity", "Internet slowdown", "Data compression", 2),
            Question(93, "Which company is known for the CUDA computing platform?", "AMD", "Intel", "NVIDIA", "Qualcomm", 3),
            Question(94, "What is the full form of EEPROM?", "Electrically Erasable Programmable Read-Only Memory", "Electronic Erasable Program Read-Only Module", "Electrical Erasable Program Read Memory", "Electronic Erased Program Read-Only Memory", 1),
            Question(95, "Which programming language was created by Guido van Rossum?", "Java", "Python", "Ruby", "C#", 2),

            Question(96, "What does SaaS stand for?", "Software as a Service", "System as a Service", "Storage as a Service", "Security as a Service", 1),
            Question(97, "Which company developed the VS Code editor?", "JetBrains", "Google", "Microsoft", "Oracle", 3),
            Question(98, "What is the default port number for HTTPS?", "80", "110", "443", "8080", 3),
            Question(99, "Which technology creates immersive computer-generated environments?", "IoT", "VPN", "Virtual Reality", "NFC", 3),
            Question(100, "Which company developed Kotlin?", "Google", "Oracle", "JetBrains", "Microsoft", 3)
        )
    }

    private fun getHistoryQuestions(): List<Question> {
        return listOf(
            Question(1, "Who was the first President of the United States?", "Thomas Jefferson", "George Washington", "John Adams", "Abraham Lincoln", 2),
            Question(2, "In which year did World War II end?", "1943", "1944", "1945", "1946", 3),
            Question(3, "Who was known as the Iron Lady?", "Margaret Thatcher", "Queen Elizabeth II", "Indira Gandhi", "Golda Meir", 1),
            Question(4, "Which civilization built the pyramids of Giza?", "Romans", "Greeks", "Egyptians", "Persians", 3),
            Question(5, "Who was the first Mughal Emperor of India?", "Akbar", "Humayun", "Babur", "Shah Jahan", 3),

            Question(6, "In which year did India gain independence?", "1945", "1946", "1947", "1948", 3),
            Question(7, "Who discovered the sea route to India in 1498?", "Christopher Columbus", "Vasco da Gama", "Ferdinand Magellan", "James Cook", 2),
            Question(8, "Which war was fought between the North and South regions of the United States?", "World War I", "American Civil War", "Revolutionary War", "War of 1812", 2),
            Question(9, "Who was the leader of Nazi Germany during World War II?", "Benito Mussolini", "Joseph Stalin", "Adolf Hitler", "Winston Churchill", 3),
            Question(10, "Which famous wall divided Berlin from 1961 to 1989?", "Great Wall", "Hadrian's Wall", "Berlin Wall", "Western Wall", 3),

            Question(11, "Who was the first Prime Minister of independent India?", "Mahatma Gandhi", "Sardar Patel", "Jawaharlal Nehru", "Rajendra Prasad", 3),
            Question(12, "The French Revolution began in which year?", "1789", "1776", "1804", "1815", 1),
            Question(13, "Who was known as the Father of the Indian Constitution?", "Jawaharlal Nehru", "Dr. B. R. Ambedkar", "Mahatma Gandhi", "Sardar Patel", 2),
            Question(14, "Which empire was ruled by Julius Caesar?", "Greek Empire", "Roman Empire", "Ottoman Empire", "Persian Empire", 2),
            Question(15, "Who was the first woman Prime Minister of India?", "Pratibha Patil", "Indira Gandhi", "Sarojini Naidu", "Sonia Gandhi", 2),

            Question(16, "Which ship carried the Pilgrims to America in 1620?", "Santa Maria", "Mayflower", "Victoria", "Endeavour", 2),
            Question(17, "Who was the famous queen of ancient Egypt?", "Cleopatra", "Nefertiti", "Hatshepsut", "Arsinoe", 1),
            Question(18, "The Battle of Plassey was fought in which year?", "1757", "1761", "1857", "1707", 1),
            Question(19, "Who founded the Maurya Empire?", "Ashoka", "Chandragupta Maurya", "Bindusara", "Harsha", 2),
            Question(20, "Which explorer completed the first circumnavigation of the Earth expedition?", "Christopher Columbus", "Vasco da Gama", "Ferdinand Magellan", "Marco Polo", 3),

            Question(21, "Who was the emperor during the golden age of the Mughal Empire?", "Babur", "Humayun", "Akbar", "Aurangzeb", 3),
            Question(22, "Which event started World War I?", "Bombing of Pearl Harbor", "Assassination of Archduke Franz Ferdinand", "Russian Revolution", "Treaty of Versailles", 2),
            Question(23, "Who was known as the Nightingale of India?", "Sarojini Naidu", "Indira Gandhi", "Annie Besant", "Kasturba Gandhi", 1),
            Question(24, "Which dynasty built the Taj Mahal?", "Maurya Dynasty", "Gupta Dynasty", "Mughal Dynasty", "Chola Dynasty", 3),
            Question(25, "Who was the first man to step on the Moon?", "Buzz Aldrin", "Neil Armstrong", "Yuri Gagarin", "Michael Collins", 2),

            Question(26, "Who was the founder of the Gupta Empire?", "Samudragupta", "Chandragupta I", "Ashoka", "Harsha", 2),
            Question(27, "Which ancient Indian university was a major center of learning?", "Nalanda", "Takshashila", "Both A and B", "Vikramashila", 3),
            Question(28, "Who wrote the Arthashastra?", "Kalidasa", "Chanakya", "Panini", "Aryabhata", 2),
            Question(29, "Which king was known as 'Devanampriya Priyadarshi'?", "Chandragupta Maurya", "Ashoka", "Harsha", "Bindusara", 2),
            Question(30, "The Indus Valley Civilization was primarily located near which river?", "Ganga", "Yamuna", "Indus", "Godavari", 3),

            Question(31, "Who founded the Delhi Sultanate?", "Qutb-ud-din Aibak", "Alauddin Khilji", "Iltutmish", "Balban", 1),
            Question(32, "Which Mughal emperor built the Red Fort in Delhi?", "Akbar", "Babur", "Shah Jahan", "Aurangzeb", 3),
            Question(33, "Who was the founder of the Sikh religion?", "Guru Gobind Singh", "Guru Arjan Dev", "Guru Nanak", "Guru Tegh Bahadur", 3),
            Question(34, "Which ruler built the city of Fatehpur Sikri?", "Humayun", "Akbar", "Jahangir", "Shah Jahan", 2),
            Question(35, "Who was known as the 'Lion of Punjab'?", "Maharaja Ranjit Singh", "Guru Gobind Singh", "Lala Lajpat Rai", "Bhagat Singh", 1),

            Question(36, "Who founded the Indian National Congress?", "A.O. Hume", "Bal Gangadhar Tilak", "Dadabhai Naoroji", "Gokhale", 1),
            Question(37, "In which year did the Jallianwala Bagh massacre occur?", "1917", "1918", "1919", "1920", 3),
            Question(38, "Who gave the slogan 'Give me blood, and I shall give you freedom'?", "Bhagat Singh", "Subhas Chandra Bose", "Tilak", "Nehru", 2),
            Question(39, "Which movement was launched by Gandhi in 1942?", "Non-Cooperation", "Civil Disobedience", "Quit India", "Swadeshi", 3),
            Question(40, "Who was the last Viceroy of British India?", "Lord Curzon", "Lord Mountbatten", "Lord Ripon", "Lord Wellesley", 2),

            Question(41, "Which ancient wonder was located in Egypt?", "Hanging Gardens", "Great Pyramid of Giza", "Temple of Artemis", "Colossus of Rhodes", 2),
            Question(42, "Who was the king of Macedonia and student of Aristotle?", "Julius Caesar", "Alexander the Great", "Leonidas", "Augustus", 2),
            Question(43, "Which civilization developed cuneiform writing?", "Egyptians", "Romans", "Mesopotamians", "Greeks", 3),
            Question(44, "Who was the first Roman Emperor?", "Julius Caesar", "Nero", "Augustus", "Constantine", 3),
            Question(45, "The Olympic Games originated in which ancient country?", "Rome", "Egypt", "Greece", "Persia", 3),

            Question(46, "Which treaty officially ended World War I?", "Treaty of Paris", "Treaty of Versailles", "Treaty of Vienna", "Treaty of Berlin", 2),
            Question(47, "Pearl Harbor was attacked by which country?", "Germany", "Italy", "Japan", "Russia", 3),
            Question(48, "Who was the Prime Minister of Britain during most of World War II?", "Neville Chamberlain", "Winston Churchill", "Tony Blair", "Margaret Thatcher", 2),
            Question(49, "In which year did World War I begin?", "1914", "1915", "1916", "1917", 1),
            Question(50, "What was the codename for the Allied invasion of Normandy?", "Operation Torch", "Operation Overlord", "Operation Market Garden", "Operation Neptune", 2),

            Question(51, "Who was the first President of independent India?", "Jawaharlal Nehru", "Rajendra Prasad", "Sardar Patel", "Dr. Ambedkar", 2),
            Question(52, "Who founded the Mauryan Empire?", "Ashoka", "Chandragupta Maurya", "Bindusara", "Harsha", 2),
            Question(53, "Which Gupta ruler is known as the Napoleon of India?", "Chandragupta I", "Samudragupta", "Skandagupta", "Harsha", 2),
            Question(54, "Who established the Mughal Empire in India?", "Akbar", "Babur", "Humayun", "Jahangir", 2),
            Question(55, "Which freedom fighter founded the Azad Hind Fauj?", "Bhagat Singh", "Subhas Chandra Bose", "Lala Lajpat Rai", "Rajguru", 2),

            Question(56, "Who was the first Governor-General of independent India?", "Rajendra Prasad", "C. Rajagopalachari", "Lord Mountbatten", "Nehru", 3),
            Question(57, "Which Chola ruler is famous for naval expeditions?", "Rajaraja Chola I", "Rajendra Chola I", "Karikala", "Vijayalaya", 2),
            Question(58, "Who built the Qutub Minar?", "Iltutmish", "Qutb-ud-din Aibak", "Alauddin Khilji", "Balban", 2),
            Question(59, "Which session of Congress declared 'Poorna Swaraj'?", "Lahore Session", "Bombay Session", "Calcutta Session", "Madras Session", 1),
            Question(60, "Who was popularly known as the Frontier Gandhi?", "Khan Abdul Ghaffar Khan", "Abul Kalam Azad", "Jinnah", "Tilak", 1),

            Question(61, "Who was the Greek historian known as the Father of History?", "Plato", "Aristotle", "Herodotus", "Socrates", 3),
            Question(62, "Which empire was ruled by Genghis Khan?", "Ottoman", "Mongol", "Roman", "Persian", 2),
            Question(63, "Who was the first Emperor of China?", "Qin Shi Huang", "Kublai Khan", "Sun Yat-sen", "Mao Zedong", 1),
            Question(64, "The Renaissance began in which country?", "France", "England", "Italy", "Germany", 3),
            Question(65, "Who painted the ceiling of the Sistine Chapel?", "Da Vinci", "Raphael", "Michelangelo", "Donatello", 3),

            Question(66, "Which US President issued the Emancipation Proclamation?", "Washington", "Lincoln", "Jefferson", "Roosevelt", 2),
            Question(67, "The American Declaration of Independence was signed in?", "1776", "1789", "1812", "1804", 1),
            Question(68, "Who was known as the Little Corporal?", "Napoleon Bonaparte", "Caesar", "Churchill", "Bismarck", 1),
            Question(69, "Who unified Germany in 1871?", "Wilhelm II", "Otto von Bismarck", "Hitler", "Frederick", 2),
            Question(70, "Which wall fell in 1989 symbolizing the end of the Cold War?", "Great Wall", "Berlin Wall", "Hadrian's Wall", "Western Wall", 2),

            Question(71, "Who wrote 'The Discovery of India'?", "Gandhi", "Nehru", "Patel", "Tagore", 2),
            Question(72, "Who was the founder of the Vijayanagara Empire?", "Harihara and Bukka", "Krishnadevaraya", "Shivaji", "Pulakeshin", 1),
            Question(73, "Which Maratha ruler was crowned in 1674?", "Sambhaji", "Shivaji Maharaj", "Bajirao I", "Shahu", 2),
            Question(74, "Who introduced the Permanent Settlement in Bengal?", "Lord Cornwallis", "Lord Curzon", "Lord Ripon", "Dalhousie", 1),
            Question(75, "Which revolt is often called India's First War of Independence?", "1857 Revolt", "Quit India", "Swadeshi", "Non-Cooperation", 1),

            Question(76, "Who was the first woman ruler of the Delhi Sultanate?", "Razia Sultan", "Noor Jahan", "Jahanara", "Chand Bibi", 1),
            Question(77, "Who composed the Prayag Prashasti?", "Kalidasa", "Banabhatta", "Harisena", "Aryabhata", 3),
            Question(78, "Which Mughal emperor banned the practice of Jizya tax for a period?", "Akbar", "Aurangzeb", "Babur", "Humayun", 1),
            Question(79, "Who was known as the Grand Old Man of India?", "Dadabhai Naoroji", "Tilak", "Gokhale", "Nehru", 1),
            Question(80, "Which Act partitioned Bengal in 1905?", "Indian Councils Act", "Partition Order of Lord Curzon", "Regulating Act", "Government of India Act", 2),

            Question(81, "Who discovered the sea route to India?", "Magellan", "Columbus", "Vasco da Gama", "Cook", 3),
            Question(82, "Which battle established British supremacy in Bengal?", "Battle of Panipat", "Battle of Plassey", "Battle of Buxar", "Battle of Haldighati", 2),
            Question(83, "Who was the founder of the Slave Dynasty?", "Qutb-ud-din Aibak", "Iltutmish", "Balban", "Khilji", 1),
            Question(84, "Which Gupta ruler issued the famous gold coins?", "Samudragupta", "Chandragupta II", "Skandagupta", "Kumaragupta", 2),
            Question(85, "Who was the mentor of Chandragupta Maurya?", "Kalidasa", "Chanakya", "Panini", "Varahamihira", 2),

            Question(86, "Which European explorer reached India by sea in 1498?", "Columbus", "Magellan", "Vasco da Gama", "Cabot", 3),
            Question(87, "Who founded the Khalsa in 1699?", "Guru Nanak", "Guru Arjan Dev", "Guru Gobind Singh", "Guru Tegh Bahadur", 3),
            Question(88, "Who led the Dandi March in 1930?", "Subhas Bose", "Mahatma Gandhi", "Patel", "Nehru", 2),
            Question(89, "Which famous speech begins with 'I have a dream'?", "John F. Kennedy", "Martin Luther King Jr.", "Lincoln", "Roosevelt", 2),
            Question(90, "Who was the first Emperor of the Maurya Dynasty?", "Ashoka", "Bindusara", "Chandragupta Maurya", "Harsha", 3),

            Question(91, "Who was the last Mughal Emperor?", "Bahadur Shah Zafar", "Aurangzeb", "Akbar II", "Shah Alam II", 1),
            Question(92, "Which war was fought between the Union and Confederacy in America?", "World War I", "American Civil War", "War of Independence", "War of 1812", 2),
            Question(93, "Who was known as the Maid of Orleans?", "Marie Curie", "Joan of Arc", "Catherine the Great", "Queen Victoria", 2),
            Question(94, "Which king built the Brihadeeswarar Temple?", "Rajendra Chola", "Rajaraja Chola I", "Karikala", "Krishnadevaraya", 2),
            Question(95, "Who founded the Forward Bloc?", "Gandhi", "Subhas Chandra Bose", "Patel", "Tilak", 2),

            Question(96, "Which civilization is credited with creating democracy?", "Roman", "Greek", "Egyptian", "Persian", 2),
            Question(97, "Who was the first Indian to become Governor-General of India?", "Rajendra Prasad", "C. Rajagopalachari", "Nehru", "Patel", 2),
            Question(98, "Who was the famous ruler defeated in the Third Battle of Panipat?", "Shivaji", "Sadashivrao Bhau", "Bajirao I", "Ranjit Singh", 2),
            Question(99, "Which ancient Indian text is a dialogue between Krishna and Arjuna?", "Ramayana", "Mahabharata", "Bhagavad Gita", "Arthashastra", 3),
            Question(100, "Who was known as the Father of the Nation in India?", "Jawaharlal Nehru", "Subhas Chandra Bose", "Mahatma Gandhi", "Sardar Patel", 3)
        )
    }

    private fun getMathQuestions(): List<Question> {
        return listOf(
            Question(1, "What is 12 × 8?", "84", "96", "88", "92", 2),
            Question(2, "What is the square root of 144?", "10", "11", "12", "13", 3),
            Question(3, "What is 25% of 200?", "25", "40", "50", "75", 3),
            Question(4, "What is the value of π approximately?", "2.14", "3.14", "4.13", "3.41", 2),
            Question(5, "How many degrees are in a right angle?", "45", "60", "90", "180", 3),

            Question(6, "What is 15 + 27?", "42", "41", "43", "44", 1),
            Question(7, "What is the cube of 3?", "9", "18", "27", "81", 3),
            Question(8, "What is 100 ÷ 4?", "20", "25", "30", "40", 2),
            Question(9, "Which number is a prime number?", "9", "15", "21", "13", 4),
            Question(10, "What is 7²?", "14", "49", "42", "56", 2),

            Question(11, "What is the perimeter of a square with side 5 cm?", "10 cm", "15 cm", "20 cm", "25 cm", 3),
            Question(12, "What is 18 × 5?", "80", "90", "95", "100", 2),
            Question(13, "What is half of 3/4?", "1/8", "3/8", "1/2", "2/3", 2),
            Question(14, "How many sides does a hexagon have?", "5", "6", "7", "8", 2),
            Question(15, "What is 20% of 150?", "20", "25", "30", "35", 3),

            Question(16, "What is the value of 9 × 9?", "72", "81", "99", "90", 2),
            Question(17, "What is the smallest even prime number?", "1", "2", "3", "4", 2),
            Question(18, "What is 45 ÷ 9?", "4", "5", "6", "7", 2),
            Question(19, "How many degrees are in a triangle?", "90", "180", "270", "360", 2),
            Question(20, "What is the square root of 81?", "7", "8", "9", "10", 3),

            Question(21, "What is 11 × 11?", "111", "121", "131", "141", 2),
            Question(22, "What is the area of a rectangle with length 8 and width 4?", "24", "28", "32", "36", 3),
            Question(23, "What is 75% as a fraction?", "1/2", "2/3", "3/4", "4/5", 3),
            Question(24, "Which number is divisible by 3?", "14", "16", "18", "20", 3),
            Question(25, "What is 13 + 29?", "40", "41", "42", "43", 3),

            Question(26, "What is 50% of 90?", "40", "45", "50", "55", 2),
            Question(27, "How many sides does an octagon have?", "6", "7", "8", "9", 3),
            Question(28, "What is 14 × 6?", "84", "72", "78", "88", 1),
            Question(29, "What is the value of 1000 ÷ 10?", "10", "100", "1000", "10000", 2),
            Question(30, "What is the next number in the sequence: 2, 4, 6, 8, ?", "9", "10", "12", "14", 2),

            Question(31, "What is the square root of 225?", "14", "15", "16", "17", 2),
            Question(32, "What is 8 × 7?", "54", "56", "58", "64", 2),
            Question(33, "Which is the largest number?", "0.5", "0.05", "0.55", "0.15", 3),
            Question(34, "How many centimeters are in 1 meter?", "10", "50", "100", "1000", 3),
            Question(35, "What is 90 ÷ 15?", "5", "6", "7", "8", 2),

            Question(36, "What is the value of 5³?", "25", "75", "125", "150", 3),
            Question(37, "What is 30% of 300?", "60", "90", "120", "150", 2),
            Question(38, "How many sides does a pentagon have?", "4", "5", "6", "7", 2),
            Question(39, "What is 17 + 18?", "34", "35", "36", "37", 2),
            Question(40, "What is the area of a square with side 9 cm?", "18", "36", "72", "81", 4),

            Question(41, "What is 144 ÷ 12?", "10", "11", "12", "13", 3),
            Question(42, "What is the Roman numeral for 10?", "V", "X", "L", "C", 2),
            Question(43, "Which fraction is equal to 0.5?", "1/3", "1/4", "1/2", "3/4", 3),
            Question(44, "What is the value of 6 × 8?", "42", "48", "54", "56", 2),
            Question(45, "What is the square root of 64?", "6", "7", "8", "9", 3),

            Question(46, "How many months make a quarter of a year?", "2", "3", "4", "6", 2),
            Question(47, "What is 19 + 21?", "38", "39", "40", "41", 3),
            Question(48, "What is the perimeter of a rectangle with length 6 and width 4?", "18", "20", "22", "24", 2),
            Question(49, "What is 10% of 500?", "25", "50", "75", "100", 2),
            Question(50, "What is the value of 2⁵?", "16", "24", "32", "64", 3),

            Question(51, "What is 16 × 4?", "56", "60", "64", "68", 3),
            Question(52, "What is the square root of 169?", "11", "12", "13", "14", 3),
            Question(53, "What is 40% of 250?", "75", "100", "125", "150", 2),
            Question(54, "How many degrees are in a straight angle?", "90", "180", "270", "360", 2),
            Question(55, "What is 21 + 34?", "54", "55", "56", "57", 2),

            Question(56, "What is 18 × 3?", "48", "52", "54", "56", 3),
            Question(57, "Which number is a multiple of 9?", "63", "65", "67", "69", 1),
            Question(58, "What is 200 ÷ 25?", "6", "7", "8", "9", 3),
            Question(59, "How many sides does a decagon have?", "8", "9", "10", "12", 3),
            Question(60, "What is the cube root of 125?", "3", "4", "5", "6", 3),

            Question(61, "What is 15% of 400?", "40", "50", "60", "70", 3),
            Question(62, "What is the value of 14²?", "186", "196", "206", "216", 2),
            Question(63, "What is 72 ÷ 8?", "8", "9", "10", "11", 2),
            Question(64, "Which number is an odd number?", "24", "36", "51", "60", 3),
            Question(65, "What is the area of a rectangle with length 12 and width 5?", "50", "55", "60", "65", 3),

            Question(66, "What is 27 + 45?", "70", "71", "72", "73", 3),
            Question(67, "What is 8³?", "256", "512", "64", "729", 2),
            Question(68, "What is 1/4 expressed as a percentage?", "20%", "25%", "30%", "40%", 2),
            Question(69, "What is the value of 99 + 1?", "99", "100", "101", "102", 2),
            Question(70, "What is the perimeter of a square with side 8 cm?", "24 cm", "28 cm", "32 cm", "36 cm", 3),

            Question(71, "What is 84 ÷ 12?", "6", "7", "8", "9", 2),
            Question(72, "What is the square root of 196?", "12", "13", "14", "15", 3),
            Question(73, "Which fraction is greater?", "1/2", "3/4", "2/5", "1/4", 2),
            Question(74, "What is 22 × 5?", "100", "105", "110", "115", 3),
            Question(75, "How many degrees are in a full circle?", "180", "270", "360", "720", 3),

            Question(76, "What is 45% of 200?", "80", "85", "90", "95", 3),
            Question(77, "What is the value of 13 × 7?", "81", "91", "101", "111", 2),
            Question(78, "What is 500 ÷ 5?", "50", "100", "150", "200", 2),
            Question(79, "Which number is divisible by both 2 and 5?", "12", "18", "20", "24", 3),
            Question(80, "What is the area of a triangle with base 10 cm and height 6 cm?", "20 cm²", "25 cm²", "30 cm²", "35 cm²", 3),

            Question(81, "What is 9 × 12?", "96", "108", "118", "128", 2),
            Question(82, "What is the square root of 256?", "14", "15", "16", "17", 3),
            Question(83, "What is 60% of 50?", "20", "25", "30", "35", 3),
            Question(84, "How many sides does a heptagon have?", "5", "6", "7", "8", 3),
            Question(85, "What is 37 + 28?", "63", "64", "65", "66", 3),

            Question(86, "What is 11³?", "121", "111", "1331", "1461", 3),
            Question(87, "What is 96 ÷ 12?", "6", "7", "8", "9", 3),
            Question(88, "Which Roman numeral represents 50?", "X", "L", "C", "D", 2),
            Question(89, "What is the value of 7 × 14?", "88", "98", "108", "118", 2),
            Question(90, "What is the perimeter of a rectangle with length 10 cm and width 3 cm?", "20 cm", "24 cm", "26 cm", "30 cm", 3),

            Question(91, "What is 5% of 300?", "10", "15", "20", "25", 2),
            Question(92, "What is the square root of 121?", "9", "10", "11", "12", 3),
            Question(93, "What is 18 + 27?", "43", "44", "45", "46", 3),
            Question(94, "Which number is a prime number?", "25", "27", "29", "33", 3),
            Question(95, "What is the value of 4⁴?", "64", "128", "256", "512", 3),

            Question(96, "What is 144 ÷ 9?", "14", "15", "16", "18", 3),
            Question(97, "What is the area of a square with side 12 cm?", "124 cm²", "134 cm²", "144 cm²", "154 cm²", 3),
            Question(98, "What is 75% of 80?", "50", "55", "60", "65", 3),
            Question(99, "How many sides does a dodecagon have?", "10", "11", "12", "13", 3),
            Question(100, "What is the value of 20 × 20?", "200", "300", "400", "500", 3)
        )
    }

    private fun getAnimeGamingQuestions(): List<Question> {
        return listOf(
            Question(1, "Who is the main protagonist of Naruto?", "Sasuke Uchiha", "Naruto Uzumaki", "Kakashi Hatake", "Gaara", 2),
            Question(2, "Which company developed Minecraft?", "Epic Games", "Mojang", "Valve", "Rockstar Games", 2),
            Question(3, "What is the name of Luffy's pirate crew in One Piece?", "Red Hair Pirates", "Heart Pirates", "Straw Hat Pirates", "Blackbeard Pirates", 3),
            Question(4, "Which game features the character Master Chief?", "Halo", "Call of Duty", "Destiny", "Fortnite", 1),
            Question(5, "Who is the electric Pokémon mascot of the Pokémon franchise?", "Charizard", "Bulbasaur", "Pikachu", "Squirtle", 3),

            Question(6, "Which anime features the Survey Corps?", "Naruto", "Attack on Titan", "Bleach", "One Piece", 2),
            Question(7, "Which company created the PlayStation console?", "Nintendo", "Sony", "Microsoft", "Sega", 2),
            Question(8, "What is the name of Goku's race in Dragon Ball?", "Saiyan", "Namekian", "Human", "Android", 1),
            Question(9, "Which game is known for building structures using blocks?", "Terraria", "Roblox", "Minecraft", "Among Us", 3),
            Question(10, "Who is the main villain in Death Note opposing Light Yagami?", "Near", "L", "Ryuk", "Mello", 2),

            Question(11, "Which company developed Fortnite?", "Epic Games", "Valve", "Ubisoft", "EA", 1),
            Question(12, "What is the name of Naruto's signature attack?", "Chidori", "Rasengan", "Amaterasu", "Byakugan", 2),
            Question(13, "Which Pokémon is known as the Fire-type starter from Kanto?", "Torchic", "Charmander", "Cyndaquil", "Tepig", 2),
            Question(14, "Which game franchise features Link as the main hero?", "Final Fantasy", "The Legend of Zelda", "Elden Ring", "Kingdom Hearts", 2),
            Question(15, "Who is the captain of Squad 7 in Naruto?", "Jiraiya", "Kakashi Hatake", "Tsunade", "Asuma", 2),

            Question(16, "Which anime is centered around alchemy and the Elric brothers?", "Bleach", "Fairy Tail", "Fullmetal Alchemist", "Black Clover", 3),
            Question(17, "What is the highest rarity ore in Minecraft's Overworld before updates introduced others?", "Iron", "Gold", "Diamond", "Coal", 3),
            Question(18, "Which game company owns Xbox?", "Sony", "Nintendo", "Microsoft", "Valve", 3),
            Question(19, "Who is the main protagonist of Attack on Titan?", "Levi Ackerman", "Armin Arlert", "Eren Yeager", "Erwin Smith", 3),
            Question(20, "Which game features the island called Verdansk?", "PUBG", "Call of Duty: Warzone", "Apex Legends", "Fortnite", 2),

            Question(21, "What is the name of the notebook used in Death Note?", "Dark Book", "Death Note", "Soul Journal", "Reaper Log", 2),
            Question(22, "Which Pokémon evolves into Charizard?", "Squirtle", "Bulbasaur", "Charmander", "Pidgey", 3),
            Question(23, "Which anime features Monkey D. Luffy?", "Bleach", "One Piece", "Naruto", "Hunter x Hunter", 2),
            Question(24, "Which game studio developed Grand Theft Auto V?", "Rockstar Games", "Ubisoft", "EA", "Bethesda", 1),
            Question(25, "Who is known as the strongest soldier in Attack on Titan?", "Eren", "Levi", "Jean", "Connie", 2),

            Question(26, "What is the name of the virtual world in Sword Art Online?", "Aincrad", "Eldia", "Soul Society", "Alfheim", 1),
            Question(27, "Which game features creepers as enemies?", "Terraria", "Minecraft", "Roblox", "Rust", 2),
            Question(28, "Who trained Naruto during the time skip?", "Kakashi", "Jiraiya", "Iruka", "Yamato", 2),
            Question(29, "Which Pokémon type is Pikachu?", "Electric", "Fire", "Normal", "Flying", 1),
            Question(30, "Which game franchise includes characters like Scorpion and Sub-Zero?", "Street Fighter", "Tekken", "Mortal Kombat", "Soulcalibur", 3),

            Question(31, "Who is the captain of the Straw Hat Pirates?", "Zoro", "Sanji", "Luffy", "Usopp", 3),
            Question(32, "Which game is famous for the phrase 'Victory Royale'?", "PUBG", "Fortnite", "Apex Legends", "Valorant", 2),
            Question(33, "What is the name of Ichigo's sword in Bleach?", "Zangetsu", "Enma", "Yoru", "Bankai", 1),
            Question(34, "Which company created Pokémon?", "Game Freak", "Capcom", "Sega", "Konami", 1),
            Question(35, "Who is Goku's eldest son?", "Goten", "Vegeta", "Gohan", "Trunks", 3),

            Question(36, "Which game features Steve as the default character?", "Roblox", "Terraria", "Minecraft", "Among Us", 3),
            Question(37, "What is the name of the hidden village where Naruto lives?", "Hidden Mist", "Hidden Cloud", "Hidden Leaf", "Hidden Sand", 3),
            Question(38, "Which anime features the Soul Society?", "Bleach", "Naruto", "Dragon Ball", "One Piece", 1),
            Question(39, "Which game company developed The Legend of Zelda series?", "Sony", "Nintendo", "Microsoft", "Valve", 2),
            Question(40, "Who is Light Yagami's Shinigami companion?", "Rem", "Ryuk", "Near", "Mello", 2),

            Question(41, "Which Pokémon is known as Pokémon #001 in the Pokédex?", "Pikachu", "Bulbasaur", "Charmander", "Squirtle", 2),
            Question(42, "Which game features Kratos as the protagonist?", "God of War", "Assassin's Creed", "Dark Souls", "Diablo", 1),
            Question(43, "Who is Naruto's father?", "Minato Namikaze", "Jiraiya", "Hiruzen Sarutobi", "Kakashi Hatake", 1),
            Question(44, "Which anime follows Tanjiro Kamado?", "Jujutsu Kaisen", "Bleach", "Demon Slayer", "Black Clover", 3),
            Question(45, "Which game is known for battle royale matches on Erangel?", "Fortnite", "PUBG", "Valorant", "Overwatch", 2),

            Question(46, "Who is the rival of Ash Ketchum in the original Pokémon anime?", "Brock", "Gary Oak", "Misty", "Tracey", 2),
            Question(47, "Which anime features the character Satoru Gojo?", "Bleach", "Jujutsu Kaisen", "Tokyo Ghoul", "Chainsaw Man", 2),
            Question(48, "Which game franchise includes the region of Hyrule?", "Final Fantasy", "Dragon Quest", "The Legend of Zelda", "Kingdom Hearts", 3),
            Question(49, "What is the name of the organization led by Pain in Naruto?", "Anbu", "Akatsuki", "Root", "Kara", 2),
            Question(50, "Which game developed by Riot Games features agents and tactical shooting?", "League of Legends", "Dota 2", "Valorant", "Overwatch", 3),

            Question(51, "Who is the captain of Squad 10 in Bleach?", "Toshiro Hitsugaya", "Byakuya Kuchiki", "Kenpachi Zaraki", "Shunsui Kyoraku", 1),
            Question(52, "Which game features the battle bus?", "PUBG", "Apex Legends", "Fortnite", "Valorant", 3),
            Question(53, "What is the name of Tanjiro's sister in Demon Slayer?", "Mitsuri", "Nezuko", "Shinobu", "Kanao", 2),
            Question(54, "Which Pokémon is known as the Legendary Electric Bird?", "Zapdos", "Articuno", "Moltres", "Lugia", 1),
            Question(55, "Which game franchise features Ezio Auditore?", "Prince of Persia", "Assassin's Creed", "Hitman", "Far Cry", 2),

            Question(56, "Who is the strongest sorcerer in Jujutsu Kaisen?", "Yuji Itadori", "Megumi Fushiguro", "Satoru Gojo", "Yuta Okkotsu", 3),
            Question(57, "Which company developed Valorant?", "Valve", "Epic Games", "Riot Games", "Blizzard", 3),
            Question(58, "What is the name of the titan shifter who possesses the Colossal Titan at the start of Attack on Titan?", "Eren Yeager", "Bertholdt Hoover", "Reiner Braun", "Armin Arlert", 2),
            Question(59, "Which game is set in the region of Teyvat?", "Genshin Impact", "Honkai Star Rail", "Elden Ring", "League of Legends", 1),
            Question(60, "Who is the main protagonist of One Punch Man?", "Genos", "Garou", "Saitama", "King", 3),

            Question(61, "Which Pokémon evolves into Blastoise?", "Wartortle", "Squirtle", "Totodile", "Mudkip", 1),
            Question(62, "Which game company created Mario?", "Sony", "Nintendo", "Sega", "Capcom", 2),
            Question(63, "What is the name of the cursed spirit inside Yuji Itadori?", "Mahito", "Sukuna", "Jogo", "Kenjaku", 2),
            Question(64, "Which game features the city of Los Santos?", "Watch Dogs", "Saints Row", "GTA V", "Cyberpunk 2077", 3),
            Question(65, "Who is the rival of Yugi Muto in Yu-Gi-Oh!?", "Joey Wheeler", "Seto Kaiba", "Bakura", "Marik", 2),

            Question(66, "Which anime features Edward and Alphonse Elric?", "Fairy Tail", "Bleach", "Fullmetal Alchemist", "Black Clover", 3),
            Question(67, "What is the highest rank in Valorant?", "Immortal", "Radiant", "Ascendant", "Legend", 2),
            Question(68, "Who is the captain of the Black Bulls in Black Clover?", "Yami Sukehiro", "Asta", "Julius Novachrono", "Nozel Silva", 1),
            Question(69, "Which game franchise includes the character Lara Croft?", "Uncharted", "Tomb Raider", "Resident Evil", "Far Cry", 2),
            Question(70, "What is the name of Gon Freecss's best friend in Hunter x Hunter?", "Kurapika", "Leorio", "Killua", "Hisoka", 3),

            Question(71, "Which Pokémon is known as the King of the Sea?", "Kyogre", "Lugia", "Lapras", "Gyarados", 2),
            Question(72, "Which game introduced the character Geralt of Rivia?", "Skyrim", "The Witcher", "Dragon Age", "Dark Souls", 2),
            Question(73, "Who is the Flame Hashira in Demon Slayer?", "Giyu Tomioka", "Tengen Uzui", "Kyojuro Rengoku", "Sanemi Shinazugawa", 3),
            Question(74, "Which company developed League of Legends?", "Valve", "Riot Games", "Blizzard", "Epic Games", 2),
            Question(75, "Who is the protagonist of My Hero Academia?", "Bakugo", "Shoto Todoroki", "Izuku Midoriya", "All Might", 3),

            Question(76, "Which game features the map Dust II?", "Valorant", "Counter-Strike", "Call of Duty", "Rainbow Six Siege", 2),
            Question(77, "What is the name of the notebook owner before Light Yagami in Death Note?", "L", "Ryuk", "Sidoh", "Nobody", 2),
            Question(78, "Which Pokémon is the mascot of Pokémon Red Version?", "Charizard", "Pikachu", "Venusaur", "Blastoise", 1),
            Question(79, "Which game franchise includes the character Solid Snake?", "Metal Gear", "Resident Evil", "Splinter Cell", "Hitman", 1),
            Question(80, "Who is known as the Symbol of Peace in My Hero Academia?", "Endeavor", "All Might", "Hawks", "Best Jeanist", 2),

            Question(81, "Which anime features the guild Fairy Tail?", "Black Clover", "Bleach", "Fairy Tail", "Blue Exorcist", 3),
            Question(82, "Which game uses V-Bucks as currency?", "Roblox", "Fortnite", "Valorant", "PUBG", 2),
            Question(83, "Who is the captain of the Straw Hat Pirates' first mate?", "Sanji", "Usopp", "Zoro", "Franky", 3),
            Question(84, "Which Pokémon type is Charizard?", "Fire only", "Fire/Flying", "Dragon/Fire", "Flying only", 2),
            Question(85, "Which game features the lands of Skyrim?", "Elder Scrolls V", "The Witcher 3", "Dark Souls III", "Dragon Age", 1),

            Question(86, "Who is the main antagonist of Dragon Ball Z's Cell Saga?", "Frieza", "Majin Buu", "Cell", "Broly", 3),
            Question(87, "Which game company developed Elden Ring with FromSoftware?", "Ubisoft", "Bandai Namco", "EA", "Capcom", 2),
            Question(88, "Which anime features the character Levi Ackerman?", "Bleach", "Attack on Titan", "Tokyo Ghoul", "Naruto", 2),
            Question(89, "What is the default currency in Roblox called?", "Coins", "Robux", "RoboCash", "Gems", 2),
            Question(90, "Who is the captain of Team 7 alongside Naruto and Sasuke?", "Jiraiya", "Kakashi", "Yamato", "Iruka", 2),

            Question(91, "Which anime follows the adventures of Asta?", "Black Clover", "Fairy Tail", "Blue Lock", "Bleach", 1),
            Question(92, "Which game features Creepers, Endermen, and Villagers?", "Terraria", "Roblox", "Minecraft", "Rust", 3),
            Question(93, "Who is the creator of the One Piece manga?", "Masashi Kishimoto", "Tite Kubo", "Eiichiro Oda", "Akira Toriyama", 3),
            Question(94, "Which Pokémon is known as the Genetic Pokémon?", "Mew", "Mewtwo", "Ditto", "Deoxys", 2),
            Question(95, "Which game franchise features the Spartan warrior Kratos?", "God of War", "Diablo", "Dark Souls", "Dragon's Dogma", 1),

            Question(96, "Who is the Water Hashira in Demon Slayer?", "Shinobu Kocho", "Giyu Tomioka", "Muichiro Tokito", "Obanai Iguro", 2),
            Question(97, "Which game company developed Minecraft before it was acquired by Microsoft?", "Valve", "Mojang", "Epic Games", "Nintendo", 2),
            Question(98, "Who is the leader of Akatsuki for most of Naruto Shippuden?", "Obito Uchiha", "Pain", "Itachi Uchiha", "Madara Uchiha", 2),
            Question(99, "Which game features champions such as Jinx, Yasuo, and Ahri?", "Dota 2", "Smite", "League of Legends", "Valorant", 3),
            Question(100, "What is the name of the dragon summoned using all seven Dragon Balls?", "Shenron", "Porunga", "Omega Shenron", "Super Shenron", 1)
        )
    }

    private fun getMoviesEntertainmentQuestions(): List<Question> {
        return listOf(
            Question(1, "Who played Iron Man in the Marvel Cinematic Universe?", "Chris Evans", "Robert Downey Jr.", "Chris Hemsworth", "Mark Ruffalo", 2),
            Question(2, "Which movie won the Academy Award for Best Picture in 1998?", "Titanic", "Good Will Hunting", "L.A. Confidential", "The Full Monty", 1),
            Question(3, "Who directed the movie 'Titanic'?", "Steven Spielberg", "Christopher Nolan", "James Cameron", "Ridley Scott", 3),
            Question(4, "Which actor played Harry Potter in the film series?", "Rupert Grint", "Tom Felton", "Daniel Radcliffe", "Matthew Lewis", 3),
            Question(5, "What is the highest-grossing film of all time (without adjusting for inflation)?", "Avengers: Endgame", "Avatar", "Titanic", "Star Wars: The Force Awakens", 2),

            Question(6, "Which movie features the character Jack Sparrow?", "Pirates of the Caribbean", "Treasure Island", "Peter Pan", "Hook", 1),
            Question(7, "Who played the Joker in 'The Dark Knight'?", "Joaquin Phoenix", "Jack Nicholson", "Heath Ledger", "Jared Leto", 3),
            Question(8, "Which film franchise features the character Frodo Baggins?", "Harry Potter", "The Hobbit", "The Lord of the Rings", "Narnia", 3),
            Question(9, "Who directed 'Jurassic Park'?", "James Cameron", "George Lucas", "Steven Spielberg", "Peter Jackson", 3),
            Question(10, "Which actor portrayed Wolverine in most X-Men films?", "Hugh Jackman", "Ryan Reynolds", "Chris Pratt", "Tom Hardy", 1),

            Question(11, "Which Bollywood actor is known as the 'King of Bollywood'?", "Salman Khan", "Aamir Khan", "Shah Rukh Khan", "Akshay Kumar", 3),
            Question(12, "Which movie won the Oscar for Best Picture in 2020?", "1917", "Joker", "Parasite", "Ford v Ferrari", 3),
            Question(13, "Who voiced Woody in the Toy Story movies?", "Tom Hanks", "Tim Allen", "Robin Williams", "Billy Crystal", 1),
            Question(14, "Which movie introduced the character Black Panther to the MCU?", "Black Panther", "Captain America: Civil War", "Avengers: Age of Ultron", "Infinity War", 2),
            Question(15, "Who played Jack Dawson in Titanic?", "Brad Pitt", "Leonardo DiCaprio", "Matt Damon", "Johnny Depp", 2),

            Question(16, "Which movie franchise features the character Ethan Hunt?", "Mission: Impossible", "James Bond", "Jason Bourne", "Kingsman", 1),
            Question(17, "Who directed the Dark Knight trilogy?", "Christopher Nolan", "Tim Burton", "Zack Snyder", "Matt Reeves", 1),
            Question(18, "Which actress played Hermione Granger?", "Emma Watson", "Keira Knightley", "Emma Stone", "Natalie Portman", 1),
            Question(19, "Which animated movie features the song 'Let It Go'?", "Moana", "Frozen", "Tangled", "Encanto", 2),
            Question(20, "Who played Captain America in the MCU?", "Chris Pratt", "Chris Evans", "Chris Hemsworth", "Sebastian Stan", 2),

            Question(21, "Which movie features the fictional African nation Wakanda?", "Black Adam", "Black Panther", "Shazam!", "Aquaman", 2),
            Question(22, "Who directed 'Avatar'?", "James Cameron", "Peter Jackson", "Ridley Scott", "George Lucas", 1),
            Question(23, "Which actor played Thor in the MCU?", "Chris Evans", "Chris Pratt", "Chris Hemsworth", "Tom Hiddleston", 3),
            Question(24, "Which film won Best Picture at the Oscars in 2024?", "Barbie", "Oppenheimer", "Poor Things", "Killers of the Flower Moon", 2),
            Question(25, "Which actor portrayed Spider-Man in the MCU films?", "Tobey Maguire", "Andrew Garfield", "Tom Holland", "Jake Gyllenhaal", 3),

            Question(26, "Who played Doctor Strange in the MCU?", "Tom Hiddleston", "Benedict Cumberbatch", "Chris Pratt", "Paul Rudd", 2),
            Question(27, "Which movie features the quote 'I'll be back'?", "Predator", "Terminator", "Commando", "Total Recall", 2),
            Question(28, "Who directed the movie 'Inception'?", "James Cameron", "Christopher Nolan", "Steven Spielberg", "Martin Scorsese", 2),
            Question(29, "Which actor played Batman in 'The Batman' (2022)?", "Ben Affleck", "Christian Bale", "Robert Pattinson", "Michael Keaton", 3),
            Question(30, "What is the name of the kingdom in Disney's Frozen?", "Arendelle", "Corona", "Atlantica", "Avalor", 1),

            Question(31, "Which Bollywood movie featured the characters Rancho, Farhan, and Raju?", "PK", "3 Idiots", "Dangal", "Chhichhore", 2),
            Question(32, "Who played Deadpool in the Deadpool films?", "Ryan Reynolds", "Hugh Jackman", "Chris Evans", "Paul Rudd", 1),
            Question(33, "Which movie won the Oscar for Best Picture in 2023?", "Avatar: The Way of Water", "Everything Everywhere All at Once", "Top Gun: Maverick", "Elvis", 2),
            Question(34, "Who voiced Buzz Lightyear in Toy Story?", "Tom Hanks", "Tim Allen", "Billy Crystal", "Robin Williams", 2),
            Question(35, "Which actor portrayed Loki in the MCU?", "Tom Hiddleston", "Chris Hemsworth", "Benedict Cumberbatch", "Sebastian Stan", 1),

            Question(36, "Which film franchise features the character Katniss Everdeen?", "Divergent", "Maze Runner", "The Hunger Games", "Twilight", 3),
            Question(37, "Who directed 'The Lord of the Rings' trilogy?", "George Lucas", "James Cameron", "Peter Jackson", "Ridley Scott", 3),
            Question(38, "Which Bollywood actor played the lead role in Dangal?", "Salman Khan", "Aamir Khan", "Shah Rukh Khan", "Ajay Devgn", 2),
            Question(39, "Which Disney movie features Simba?", "Tarzan", "The Lion King", "Jungle Book", "Bambi", 2),
            Question(40, "Who played Black Widow in the MCU?", "Elizabeth Olsen", "Scarlett Johansson", "Brie Larson", "Natalie Portman", 2),

            Question(41, "Which movie features the character Neo?", "The Matrix", "Blade Runner", "Tron", "Minority Report", 1),
            Question(42, "Who played the main role in the movie 'Joker' (2019)?", "Heath Ledger", "Joaquin Phoenix", "Jared Leto", "Christian Bale", 2),
            Question(43, "Which Bollywood movie became India's first official Oscar winner for Best Original Song?", "RRR", "Lagaan", "Dangal", "PK", 1),
            Question(44, "What is the name of the clownfish in Finding Nemo?", "Marlin", "Dory", "Nemo", "Gill", 3),
            Question(45, "Which actor played James Bond in 'Casino Royale'?", "Pierce Brosnan", "Roger Moore", "Daniel Craig", "Sean Connery", 3),

            Question(46, "Who directed the movie 'Interstellar'?", "Christopher Nolan", "Steven Spielberg", "Denis Villeneuve", "James Cameron", 1),
            Question(47, "Which MCU movie first introduced Thanos in a major role?", "Guardians of the Galaxy", "Avengers: Infinity War", "The Avengers", "Thor: Ragnarok", 1),
            Question(48, "Which actor played the genie in Disney's live-action Aladdin (2019)?", "Will Smith", "Jamie Foxx", "Chris Rock", "Kevin Hart", 1),
            Question(49, "Which streaming series features the character Eleven?", "The Boys", "Dark", "Stranger Things", "Wednesday", 3),
            Question(50, "Who played Rocky Balboa in the Rocky film series?", "Arnold Schwarzenegger", "Sylvester Stallone", "Jean-Claude Van Damme", "Bruce Willis", 2),

            Question(51, "Which MCU movie features the battle of Wakanda against Thanos's army?", "Black Panther", "Avengers: Infinity War", "Avengers: Endgame", "Captain America: Civil War", 2),
            Question(52, "Who directed the movie 'Oppenheimer'?", "Christopher Nolan", "Denis Villeneuve", "Steven Spielberg", "Martin Scorsese", 1),
            Question(53, "Which actor played Aquaman in the DC Extended Universe?", "Jason Momoa", "Henry Cavill", "Ben Affleck", "Ezra Miller", 1),
            Question(54, "What is the name of the cowboy doll in Toy Story?", "Buzz", "Woody", "Jessie", "Bullseye", 2),
            Question(55, "Which Bollywood film is based on the life of cricketer Mahendra Singh Dhoni?", "83", "Jersey", "M.S. Dhoni: The Untold Story", "Shabaash Mithu", 3),

            Question(56, "Who played Superman in 'Man of Steel'?", "Brandon Routh", "Henry Cavill", "Tom Welling", "Ben Affleck", 2),
            Question(57, "Which movie features the quote 'May the Force be with you'?", "Star Trek", "Star Wars", "Guardians of the Galaxy", "Dune", 2),
            Question(58, "Which animated movie features a robot named WALL-E?", "Big Hero 6", "Robots", "WALL-E", "Bolt", 3),
            Question(59, "Who played the role of Tony Stark's assistant Happy Hogan?", "Jon Favreau", "Paul Bettany", "Clark Gregg", "Don Cheadle", 1),
            Question(60, "Which Bollywood actor starred as Sultan Ali Khan in the movie 'Sultan'?", "Aamir Khan", "Salman Khan", "Shah Rukh Khan", "Ranveer Singh", 2),

            Question(61, "Which movie won the Academy Award for Best Picture in 2022?", "Dune", "CODA", "The Power of the Dog", "Belfast", 2),
            Question(62, "Who directed 'Pulp Fiction'?", "Martin Scorsese", "Quentin Tarantino", "Guy Ritchie", "Ridley Scott", 2),
            Question(63, "Which MCU character is known as the Winter Soldier?", "Sam Wilson", "Bucky Barnes", "Clint Barton", "Nick Fury", 2),
            Question(64, "What is the name of the kingdom in Disney's Tangled?", "Arendelle", "Corona", "Atlantis", "DunBroch", 2),
            Question(65, "Which actor played Dr. John Watson in the Sherlock Holmes films alongside Robert Downey Jr.?", "Jude Law", "Tom Hardy", "Mark Strong", "Benedict Cumberbatch", 1),

            Question(66, "Which Bollywood movie features the song 'Naatu Naatu'?", "Pushpa", "KGF Chapter 2", "RRR", "Baahubali 2", 3),
            Question(67, "Who voiced Elsa in Disney's Frozen?", "Kristen Bell", "Idina Menzel", "Emma Stone", "Amy Adams", 2),
            Question(68, "Which actor played Black Panther in the MCU?", "Michael B. Jordan", "Chadwick Boseman", "Anthony Mackie", "Don Cheadle", 2),
            Question(69, "Which film franchise features the character Dom Toretto?", "Mission: Impossible", "Fast & Furious", "Transporter", "John Wick", 2),
            Question(70, "Who played Wednesday Addams in the Netflix series 'Wednesday'?", "Millie Bobby Brown", "Emma Myers", "Jenna Ortega", "Sadie Sink", 3),

            Question(71, "Which MCU movie marked the first appearance of Spider-Man?", "Spider-Man: Homecoming", "Captain America: Civil War", "Avengers: Infinity War", "Iron Man 3", 2),
            Question(72, "Who directed the movie 'The Avengers' (2012)?", "Jon Favreau", "Joss Whedon", "James Gunn", "Taika Waititi", 2),
            Question(73, "Which Bollywood blockbuster features the characters Jai and Veeru?", "Sholay", "Deewar", "Don", "Amar Akbar Anthony", 1),
            Question(74, "What is the name of the dragon in Disney's Mulan?", "Mushu", "Shenron", "Toothless", "Falkor", 1),
            Question(75, "Which actor played John Wick in the John Wick film series?", "Keanu Reeves", "Tom Cruise", "Jason Statham", "Matt Damon", 1),

            Question(76, "Who directed the movie 'Jaws'?", "Steven Spielberg", "James Cameron", "George Lucas", "Ridley Scott", 1),
            Question(77, "Which MCU character says 'I can do this all day'?", "Iron Man", "Thor", "Captain America", "Hulk", 3),
            Question(78, "Which actor portrayed Doctor Octopus in Spider-Man 2 (2004)?", "Willem Dafoe", "Alfred Molina", "Jamie Foxx", "Thomas Haden Church", 2),
            Question(79, "What is the name of the fish with memory loss in Finding Nemo?", "Nemo", "Coral", "Dory", "Gill", 3),
            Question(80, "Which Bollywood actor played the lead role in the movie 'PK'?", "Salman Khan", "Aamir Khan", "Ranbir Kapoor", "Hrithik Roshan", 2),

            Question(81, "Which film franchise features the character Indiana Jones?", "National Treasure", "The Mummy", "Indiana Jones", "Uncharted", 3),
            Question(82, "Who played Captain Jack Sparrow in the Pirates of the Caribbean films?", "Orlando Bloom", "Johnny Depp", "Geoffrey Rush", "Javier Bardem", 2),
            Question(83, "Which MCU movie introduced Captain Marvel?", "Avengers: Endgame", "Captain Marvel", "Infinity War", "Guardians of the Galaxy", 2),
            Question(84, "Which actor played Batman in 'The Dark Knight' trilogy?", "Ben Affleck", "Robert Pattinson", "Christian Bale", "Michael Keaton", 3),
            Question(85, "What is the name of the talking snowman in Frozen?", "Olaf", "Sven", "Kristoff", "Hans", 1),

            Question(86, "Which movie won the Academy Award for Best Picture in 2021?", "Nomadland", "The Father", "Minari", "Mank", 1),
            Question(87, "Who directed the movie 'Gladiator'?", "Ridley Scott", "Christopher Nolan", "Martin Scorsese", "Peter Jackson", 1),
            Question(88, "Which Bollywood movie tells the story of wrestler Mahavir Singh Phogat and his daughters?", "Sultan", "Dangal", "Chak De! India", "Mary Kom", 2),
            Question(89, "Which actor portrayed Hawkeye in the MCU?", "Jeremy Renner", "Paul Rudd", "Mark Ruffalo", "Tom Hiddleston", 1),
            Question(90, "Which streaming series follows chemistry teacher Walter White?", "Better Call Saul", "Ozark", "Breaking Bad", "Narcos", 3),

            Question(91, "Which Disney movie features the character Maui?", "Moana", "Frozen", "Encanto", "Brave", 1),
            Question(92, "Who played the role of Bruce Wayne in the 1989 Batman film?", "Michael Keaton", "Val Kilmer", "George Clooney", "Ben Affleck", 1),
            Question(93, "Which MCU actor plays Star-Lord?", "Chris Evans", "Chris Pratt", "Chris Hemsworth", "Sebastian Stan", 2),
            Question(94, "Which movie features the fictional park Isla Nublar?", "King Kong", "Jurassic Park", "Avatar", "The Lost World", 2),
            Question(95, "Who directed the movie 'Dune' (2021)?", "Denis Villeneuve", "Christopher Nolan", "James Cameron", "Ridley Scott", 1),

            Question(96, "Which Bollywood actor is known as 'Mr. Perfectionist'?", "Salman Khan", "Shah Rukh Khan", "Aamir Khan", "Akshay Kumar", 3),
            Question(97, "What is the name of Andy's favorite toy in Toy Story?", "Buzz Lightyear", "Woody", "Rex", "Slinky Dog", 2),
            Question(98, "Which actor played the villain Thanos in the MCU?", "Josh Brolin", "Vin Diesel", "Dave Bautista", "Bradley Cooper", 1),
            Question(99, "Which Netflix series is based on a deadly competition for a cash prize?", "Money Heist", "Squid Game", "Dark", "Alice in Borderland", 2),
            Question(100, "Which movie features the quote 'Why so serious?'?", "Batman Begins", "The Dark Knight", "Joker", "Suicide Squad", 2)
        )
    }

}