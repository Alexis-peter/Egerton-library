<%@page import="java.util.Date, java.text.SimpleDateFormat, java.util.Calendar"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Egerton University Library | Transforming Lives</title>
    <style>
        :root {
            --egerton-green: #006400;
            --egerton-gold: #CFB53B;
            --light-bg: #f9f9f9;
            --card-shadow: 0 4px 12px rgba(0,0,0,0.08);
            --transition: all 0.3s ease;
        }
        * { box-sizing: border-box; }
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            line-height: 1.6;
            margin: 0;
            background-color: #f4f4f4;
            scroll-behavior: smooth;
        }
        /* Navbar */
        .navbar {
            background: var(--egerton-green);
            color: white;
            padding: 10px 20px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            position: sticky;
            top: 0;
            z-index: 1000;
            box-shadow: 0 2px 8px rgba(0,0,0,0.2);
        }
        .navbar .logo {
            font-size: 1.4rem;
            font-weight: bold;
            color: white;
            text-decoration: none;
        }
        .navbar .datetime {
            font-size: 0.95rem;
            background: rgba(255,255,255,0.15);
            padding: 5px 15px;
            border-radius: 20px;
            backdrop-filter: blur(4px);
        }
        .container {
            max-width: 1100px;
            margin: 30px auto;
            padding: 0 20px;
        }
        .card {
            background: #fff;
            border-radius: 12px;
            box-shadow: var(--card-shadow);
            padding: 25px;
            margin-bottom: 30px;
        }
        h1 {
            color: var(--egerton-green);
            text-align: center;
            margin-top: 0;
            font-size: 2.4rem;
            text-shadow: 1px 1px 0 rgba(0,0,0,0.05);
        }
        h2 {
            color: #333;
            border-bottom: 3px solid var(--egerton-green);
            padding-bottom: 8px;
            margin-top: 25px;
            display: flex;
            align-items: center;
            gap: 10px;
        }
        .subtitle {
            color: var(--egerton-gold);
            font-weight: 500;
            text-align: center;
            margin-bottom: 25px;
        }
        /* Search bar */
        .search-box {
            display: flex;
            justify-content: center;
            margin-bottom: 25px;
        }
        .search-box input {
            width: 100%;
            max-width: 500px;
            padding: 12px 20px;
            border: 2px solid var(--egerton-green);
            border-radius: 30px;
            font-size: 1rem;
            outline: none;
            transition: var(--transition);
        }
        .search-box input:focus {
            box-shadow: 0 0 12px rgba(0,100,0,0.3);
            border-color: var(--egerton-gold);
        }
        /* Subject cards grid */
        .subjects-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
            gap: 20px;
        }
        .subject-card {
            background: #fff;
            border-left: 5px solid var(--egerton-green);
            border-radius: 8px;
            padding: 20px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.06);
            transition: transform 0.25s, box-shadow 0.25s;
            cursor: pointer;
            position: relative;
            overflow: hidden;
        }
        .subject-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 8px 20px rgba(0,0,0,0.15);
            border-left-color: var(--egerton-gold);
        }
        .subject-name {
            font-weight: 700;
            font-size: 1.3rem;
            color: var(--egerton-green);
            margin-bottom: 10px;
        }
        .subject-desc {
            color: #555;
            font-size: 0.95rem;
        }
        .hidden {
            display: none !important;
        }
        /* Guidelines */
        .guidelines {
            background: #fff9e6;
            padding: 20px;
            border: 1px dashed var(--egerton-green);
            border-radius: 8px;
            margin-top: 15px;
        }
        .guidelines ul {
            list-style-type: '📘 ';
            padding-left: 20px;
        }
        .guidelines li {
            margin-bottom: 8px;
        }
        /* Back to top */
        #backToTop {
            position: fixed;
            bottom: 30px;
            right: 30px;
            background: var(--egerton-green);
            color: white;
            border: none;
            border-radius: 50%;
            width: 45px;
            height: 45px;
            font-size: 1.5rem;
            cursor: pointer;
            display: none;
            box-shadow: 0 4px 10px rgba(0,0,0,0.3);
            transition: var(--transition);
            z-index: 999;
        }
        #backToTop:hover {
            background: var(--egerton-gold);
        }
        footer {
            text-align: center;
            padding: 15px;
            color: #888;
            font-size: 0.85rem;
        }
        .greeting {
            font-weight: bold;
            color: var(--egerton-green);
            font-size: 1.1rem;
            margin-bottom: 10px;
        }
        @media (max-width: 600px) {
            h1 { font-size: 1.8rem; }
            .navbar { flex-direction: column; gap: 8px; }
        }
    </style>
</head>
<body>
    <%
        // ---- Expanded subjects list (11 departments) ----
        String[][] subjects = {
            {"English & Linguistics", "Resources for language mastery, creative writing, and literature studies. Enhance communication and appreciate global & African literary works."},
            {"Law", "Essential legal documents, Kenyan statutes, and international law journals. Understand judicial systems, legal drafting, and constitutional frameworks."},
            {"Computer Science", "Software engineering, networking, AI, and modern programming tools. Driving the digital frontier at Egerton."},
            {"Mathematics", "Pure and applied mathematics: calculus, statistics, and algebraic structures for scientific and engineering analysis."},
            {"Biology & Chemistry", "Botany, organic chemistry, microbiology – reflecting Egerton’s strong agricultural roots and commitment to scientific research."},
            {"Physics", "Classical mechanics, thermodynamics, and modern quantum physics. Supporting lab experiments and theoretical understanding."},
            {"Agriculture & Environmental Science", "Crop science, soil management, climate studies – core to Egerton's identity as a leading agricultural institution."},
            {"Education", "Curriculum development, psychology of learning, and teaching methodologies for future educators."},
            {"Business & Economics", "Finance, marketing, management, and entrepreneurship. Building future leaders in commerce and industry."},
            {"History & Political Science", "Explore historical events, political theories, and governance systems across the globe."},
            {"Engineering & Technology", "Civil, electrical, and mechanical engineering textbooks, plus emerging technologies."}
        };

        // Dynamic date & time
        Date now = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, d MMMM yyyy");
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
        
        // Time-based greeting
        Calendar cal = Calendar.getInstance();
        int hour = cal.get(Calendar.HOUR_OF_DAY);
        String greeting;
        if (hour < 12) greeting = "Good morning";
        else if (hour < 17) greeting = "Good afternoon";
        else greeting = "Good evening";
    %>

    <!-- Sticky Navbar with live date/time -->
    <nav class="navbar">
        <a href="#" class="logo">📚 Egerton University Library</a>
        <div class="datetime" id="liveDateTime">
            <%= dateFormat.format(now) %> | <%= timeFormat.format(now) %>
        </div>
    </nav>

    <div class="container">
        <div class="card">
            <h1>Welcome to Egerton University Library</h1>
            <p class="greeting"><%= greeting %>, Scholar!</p>
            <p class="subtitle">"Transforming Lives through Quality Education"</p>
            <p>
                The Egerton University Library is the heart of academic life, offering vast resources to support research, 
                innovation, and learning. Our conducive environment invites you to explore academic literature, digital databases, 
                and historical archives that empower excellence across all fields of study.
            </p>

            <h2>🔍 Explore Library Subjects</h2>
            <!-- Interactive search -->
            <div class="search-box">
                <input type="text" id="subjectSearch" placeholder="Search subjects (e.g. Law, Biology)..." autocomplete="off">
            </div>

            <!-- Subjects grid dynamically generated -->
            <div class="subjects-grid" id="subjectsContainer">
                <% for(String[] subj : subjects) { 
                    String name = subj[0];
                    String desc = subj[1];
                %>
                <div class="subject-card" data-subject-name="<%= name.toLowerCase() %>">
                    <div class="subject-name"><%= name %></div>
                    <p class="subject-desc"><%= desc %></p>
                </div>
                <% } %>
            </div>
        </div>

        <!-- Guidelines -->
        <div class="card">
            <h2>📋 Library Guidelines</h2>
            <div class="guidelines">
                <ul>
                    <li>Silence must be maintained at all times within the library halls.</li>
                    <li>A valid Student ID card is mandatory for borrowing any library materials.</li>
                    <li>Eating and drinking inside the library is strictly prohibited.</li>
                    <li>Handle books with care; marking or tearing pages is a punishable offense.</li>
                    <li>Laptops are allowed; please set mobile phones to silent mode.</li>
                    <li>Return borrowed items by the due date to avoid fines.</li>
                </ul>
            </div>
        </div>
    </div>

    <!-- Back to Top Button -->
    <button id="backToTop" title="Go to top">⬆</button>

    <footer>
        &copy; <%= Calendar.getInstance().get(Calendar.YEAR) %> Egerton University. All rights reserved.
    </footer>

    <!-- JavaScript for interactivity -->
    <script>
        // Live clock update every second
        function updateClock() {
            const now = new Date();
            const optionsDate = { weekday: 'long', year: 'numeric', month: 'long', day: 'numeric' };
            const dateStr = now.toLocaleDateString('en-KE', optionsDate);
            const timeStr = now.toLocaleTimeString('en-KE', { hour: '2-digit', minute: '2-digit', second: '2-digit' });
            document.getElementById('liveDateTime').textContent = dateStr + ' | ' + timeStr;
        }
        setInterval(updateClock, 1000);
        updateClock(); // initial call

        // Search / filter subjects
        const searchInput = document.getElementById('subjectSearch');
        const subjectCards = document.querySelectorAll('.subject-card');

        searchInput.addEventListener('input', function() {
            const filter = this.value.trim().toLowerCase();
            subjectCards.forEach(card => {
                const subjectName = card.getAttribute('data-subject-name') || '';
                if (subjectName.includes(filter)) {
                    card.classList.remove('hidden');
                } else {
                    card.classList.add('hidden');
                }
            });
        });

        // Back to Top button display
        const backToTopBtn = document.getElementById('backToTop');
        window.addEventListener('scroll', () => {
            if (window.scrollY > 300) {
                backToTopBtn.style.display = 'block';
            } else {
                backToTopBtn.style.display = 'none';
            }
        });
        backToTopBtn.addEventListener('click', () => {
            window.scrollTo({ top: 0, behavior: 'smooth' });
        });

        // Optional: click on card to show a quick alert
        subjectCards.forEach(card => {
            card.addEventListener('click', function(e) {
                const name = this.querySelector('.subject-name').textContent;
                alert('You selected: ' + name + '\nVisit the library for related resources!');
            });
        });
    </script>
</body>
</html>