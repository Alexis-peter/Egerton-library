import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/library")
public class NewServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter(); 

        // ---- Data (same as JSP arrays) ----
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

        // Course mapping (key = subject name in lowercase, exactly as used in JS)
        Map<String, String[]> subjectCourses = new LinkedHashMap<>();
        subjectCourses.put("english & linguistics", new String[]{"Classical Literature", "Grammar"});
        subjectCourses.put("law", new String[]{"Kenyan Constitution"});
        subjectCourses.put("computer science", new String[]{"COMP 361: Software Engineering", "COMP 341: Web Development", "COMP 371: Networking"});
        subjectCourses.put("mathematics", new String[]{"MATHS132: Integral Calculus", "MATHS122: Differential Calculus", "MATHS101: Basic Mathematics"});
        subjectCourses.put("biology & chemistry", new String[]{"Organic Zoology", "Chemistry", "Basic Chemistry"});
        subjectCourses.put("physics", new String[]{"Kinetic Motion", "Newton's Law of Relativity"});
        subjectCourses.put("agriculture & environmental science", new String[]{"Livestock Rearing", "Crop Farming"});
        subjectCourses.put("education", new String[]{"Maths", "English", "Kiswahili"});
        subjectCourses.put("business & economics", new String[]{"Ecommerce", "Business Principles"});
        subjectCourses.put("history & political science", new String[]{"World War 1", "World War 2"});
        subjectCourses.put("engineering & technology", new String[]{"Basic Machinery", "Structural Design"});

        // ---- Date / Time / Greeting ----
        Date now = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, d MMMM yyyy");
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
        Calendar cal = Calendar.getInstance();
        int hour = cal.get(Calendar.HOUR_OF_DAY);
        String greeting;
        if (hour < 12) greeting = "Good morning";
        else if (hour < 17) greeting = "Good afternoon";
        else greeting = "Good evening";

        // ---- Build HTML ----
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"en\">");
        out.println("<head>");
        out.println("    <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">");
        out.println("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
        out.println("    <title>Egerton University Library | Transforming Lives</title>");
        out.println("    <style>");
        out.println("        :root {");
        out.println("            --egerton-green: #006400;");
        out.println("            --egerton-gold: #CFB53B;");
        out.println("            --light-bg: #f9f9f9;");
        out.println("            --card-shadow: 0 4px 12px rgba(0,0,0,0.08);");
        out.println("            --transition: all 0.3s ease;");
        out.println("        }");
        out.println("        * { box-sizing: border-box; }");
        out.println("        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; line-height: 1.6; margin: 0; background-color: #f4f4f4; scroll-behavior: smooth; }");
        out.println("        .navbar { background: var(--egerton-green); color: white; padding: 10px 20px; display: flex; justify-content: space-between; align-items: center; position: sticky; top: 0; z-index: 1000; box-shadow: 0 2px 8px rgba(0,0,0,0.2); }");
        out.println("        .navbar .logo { font-size: 1.4rem; font-weight: bold; color: white; text-decoration: none; }");
        out.println("        .navbar .datetime { font-size: 0.95rem; background: rgba(255,255,255,0.15); padding: 5px 15px; border-radius: 20px; backdrop-filter: blur(4px); }");
        out.println("        .container { max-width: 1100px; margin: 30px auto; padding: 0 20px; }");
        out.println("        .card { background: #fff; border-radius: 12px; box-shadow: var(--card-shadow); padding: 25px; margin-bottom: 30px; }");
        out.println("        h1 { color: var(--egerton-green); text-align: center; margin-top: 0; font-size: 2.4rem; text-shadow: 1px 1px 0 rgba(0,0,0,0.05); }");
        out.println("        h2 { color: #333; border-bottom: 3px solid var(--egerton-green); padding-bottom: 8px; margin-top: 25px; display: flex; align-items: center; gap: 10px; }");
        out.println("        .subtitle { color: var(--egerton-gold); font-weight: 500; text-align: center; margin-bottom: 25px; }");
        out.println("        .search-box { display: flex; justify-content: center; margin-bottom: 25px; }");
        out.println("        .search-box input { width: 100%; max-width: 500px; padding: 12px 20px; border: 2px solid var(--egerton-green); border-radius: 30px; font-size: 1rem; outline: none; transition: var(--transition); }");
        out.println("        .search-box input:focus { box-shadow: 0 0 12px rgba(0,100,0,0.3); border-color: var(--egerton-gold); }");
        out.println("        .subjects-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(280px, 1fr)); gap: 20px; }");
        out.println("        .subject-card { background: #fff; border-left: 5px solid var(--egerton-green); border-radius: 8px; padding: 20px; box-shadow: 0 2px 8px rgba(0,0,0,0.06); transition: transform 0.25s, box-shadow 0.25s; cursor: pointer; position: relative; overflow: hidden; }");
        out.println("        .subject-card:hover { transform: translateY(-5px); box-shadow: 0 8px 20px rgba(0,0,0,0.15); border-left-color: var(--egerton-gold); }");
        out.println("        .subject-name { font-weight: 700; font-size: 1.3rem; color: var(--egerton-green); margin-bottom: 10px; }");
        out.println("        .subject-desc { color: #555; font-size: 0.95rem; }");
        out.println("        .hidden { display: none !important; }");
        out.println("        .course-list { background: #f0f7f0; border-left: 5px solid var(--egerton-green); border-radius: 8px; padding: 25px; margin-top: 20px; animation: fadeIn 0.3s ease; }");
        out.println("        @keyframes fadeIn { from { opacity: 0; transform: translateY(-10px); } to { opacity: 1; transform: translateY(0); } }");
        out.println("        .course-list h3 { color: var(--egerton-green); margin-top: 0; }");
        out.println("        .course-list ul { list-style-type: none; padding-left: 0; }");
        out.println("        .course-list li { padding: 10px 15px; margin-bottom: 8px; background: white; border-radius: 6px; font-size: 1.1rem; font-weight: 500; color: #333; box-shadow: 0 1px 3px rgba(0,0,0,0.05); transition: var(--transition); }");
        out.println("        .course-list li:hover { background: #e6f2e6; transform: translateX(5px); }");
        out.println("        .back-link { display: inline-block; margin-top: 20px; color: var(--egerton-green); font-weight: bold; cursor: pointer; text-decoration: underline; transition: var(--transition); }");
        out.println("        .back-link:hover { color: var(--egerton-gold); }");
        out.println("        .guidelines { background: #fff9e6; padding: 20px; border: 1px dashed var(--egerton-green); border-radius: 8px; margin-top: 15px; }");
        out.println("        .guidelines ul { list-style-type: '📘 '; padding-left: 20px; }");
        out.println("        .guidelines li { margin-bottom: 8px; }");
        out.println("        #backToTop { position: fixed; bottom: 30px; right: 30px; background: var(--egerton-green); color: white; border: none; border-radius: 50%; width: 45px; height: 45px; font-size: 1.5rem; cursor: pointer; display: none; box-shadow: 0 4px 10px rgba(0,0,0,0.3); transition: var(--transition); z-index: 999; }");
        out.println("        #backToTop:hover { background: var(--egerton-gold); }");
        out.println("        footer { text-align: center; padding: 15px; color: #888; font-size: 0.85rem; }");
        out.println("        .greeting { font-weight: bold; color: var(--egerton-green); font-size: 1.1rem; margin-bottom: 10px; }");
        out.println("        @media (max-width: 600px) { h1 { font-size: 1.8rem; } .navbar { flex-direction: column; gap: 8px; } }");
        out.println("    </style>");
        out.println("</head>");
        out.println("<body>");
        out.println("    <nav class=\"navbar\">");
        out.println("        <a href=\"#\" class=\"logo\">📚 Egerton University Library</a>");
        out.println("        <div class=\"datetime\" id=\"liveDateTime\">" + dateFormat.format(now) + " | " + timeFormat.format(now) + "</div>");
        out.println("    </nav>");
        out.println("    <div class=\"container\">");
        out.println("        <div class=\"card\">");
        out.println("            <h1>Welcome to Egerton University Library</h1>");
        out.println("            <p class=\"greeting\">" + greeting + ", Scholar!</p>");
        out.println("            <p class=\"subtitle\">\"Transforming Lives through Quality Education\"</p>");
        out.println("            <p>The Egerton University Library is the heart of academic life, offering vast resources to support research, innovation, and learning. Our conducive environment invites you to explore academic literature, digital databases, and historical archives that empower excellence across all fields of study.</p>");

        // Subjects Section
        out.println("            <div id=\"subjectsSection\">");
        out.println("                <h2>🔍 Explore Library Subjects</h2>");
        out.println("                <div class=\"search-box\">");
        out.println("                    <input type=\"text\" id=\"subjectSearch\" placeholder=\"Search subjects (e.g. Law, Biology)...\" autocomplete=\"off\">");
        out.println("                </div>");
        out.println("                <div class=\"subjects-grid\" id=\"subjectsContainer\">");

        for (String[] subj : subjects) {
            String name = subj[0];
            String desc = subj[1];
            out.println("                    <div class=\"subject-card\" data-subject-name=\"" + name.toLowerCase() + "\">");
            out.println("                        <div class=\"subject-name\">" + name + "</div>");
            out.println("                        <p class=\"subject-desc\">" + desc + "</p>");
            out.println("                    </div>");
        }

        out.println("                </div>");
        out.println("            </div>");

        // Courses Section (hidden initially)
        out.println("            <div id=\"coursesSection\" class=\"hidden\">");
        out.println("                <h2 id=\"coursesHeading\">📐 Courses</h2>");
        out.println("                <div class=\"course-list\" id=\"courseList\"></div>");
        out.println("                <div class=\"back-link\" id=\"backToSubjects\">← Back to All Subjects</div>");
        out.println("            </div>");
        out.println("        </div>");

        // Guidelines
        out.println("        <div class=\"card\">");
        out.println("            <h2>📋 Library Guidelines</h2>");
        out.println("            <div class=\"guidelines\">");
        out.println("                <ul>");
        out.println("                    <li>Silence must be maintained at all times within the library halls.</li>");
        out.println("                    <li>A valid Student ID card is mandatory for borrowing any library materials.</li>");
        out.println("                    <li>Eating and drinking inside the library is strictly prohibited.</li>");
        out.println("                    <li>Handle books with care; marking or tearing pages is a punishable offense.</li>");
        out.println("                    <li>Laptops are allowed; please set mobile phones to silent mode.</li>");
        out.println("                    <li>Return borrowed items by the due date to avoid fines.</li>");
        out.println("                </ul>");
        out.println("            </div>");
        out.println("        </div>");
        out.println("    </div>");
        out.println("    <button id=\"backToTop\" title=\"Go to top\">⬆</button>");
        out.println("    <footer>&copy; " + Calendar.getInstance().get(Calendar.YEAR) + " Egerton University. All rights reserved.</footer>");

        // ======== Inline JavaScript ========
        out.println("    <script>");
        out.println("        // Live clock");
        out.println("        function updateClock() {");
        out.println("            const now = new Date();");
        out.println("            const optionsDate = { weekday: 'long', year: 'numeric', month: 'long', day: 'numeric' };");
        out.println("            const dateStr = now.toLocaleDateString('en-KE', optionsDate);");
        out.println("            const timeStr = now.toLocaleTimeString('en-KE', { hour: '2-digit', minute: '2-digit', second: '2-digit' });");
        out.println("            document.getElementById('liveDateTime').textContent = dateStr + ' | ' + timeStr;");
        out.println("        }");
        out.println("        setInterval(updateClock, 1000);");
        out.println("        updateClock();");

        out.println("        // Search filter");
        out.println("        const searchInput = document.getElementById('subjectSearch');");
        out.println("        const subjectCards = document.querySelectorAll('.subject-card');");
        out.println("        searchInput.addEventListener('input', function() {");
        out.println("            const filter = this.value.trim().toLowerCase();");
        out.println("            subjectCards.forEach(card => {");
        out.println("                const subjectName = card.getAttribute('data-subject-name') || '';");
        out.println("                card.classList.toggle('hidden', !subjectName.includes(filter));");
        out.println("            });");
        out.println("        });");

        out.println("        // Back to top");
        out.println("        const backToTopBtn = document.getElementById('backToTop');");
        out.println("        window.addEventListener('scroll', () => {");
        out.println("            backToTopBtn.style.display = window.scrollY > 300 ? 'block' : 'none';");
        out.println("        });");
        out.println("        backToTopBtn.addEventListener('click', () => {");
        out.println("            window.scrollTo({ top: 0, behavior: 'smooth' });");
        out.println("        });");

        // Build JavaScript object for courses
        out.println("        const subjectCourses = {");
        boolean first = true;
        for (Map.Entry<String, String[]> entry : subjectCourses.entrySet()) {
            if (!first) out.println(",");
            out.print("            \"" + entry.getKey() + "\": [");
            String[] courses = entry.getValue();
            for (int i = 0; i < courses.length; i++) {
                out.print("\"" + courses[i] + "\"");
                if (i < courses.length - 1) out.print(", ");
            }
            out.print("]");
            first = false;
        }
        out.println();
        out.println("        };");

        out.println("        const subjectsSection = document.getElementById('subjectsSection');");
        out.println("        const coursesSection = document.getElementById('coursesSection');");
        out.println("        const coursesHeading = document.getElementById('coursesHeading');");
        out.println("        const courseListDiv = document.getElementById('courseList');");
        out.println("        const backToSubjectsLink = document.getElementById('backToSubjects');");

        out.println("        function showCourses(subjectName) {");
        out.println("            const key = subjectName.trim().toLowerCase();");
        out.println("            const courses = subjectCourses[key];");
        out.println("            if (!courses || courses.length === 0) {");
        out.println("                alert('No course information available for ' + subjectName);");
        out.println("                return;");
        out.println("            }");
        out.println("            coursesHeading.textContent = '📐 ' + subjectName + ' Courses';");
        out.println("            let html = '<h3>Available Courses</h3><ul>';");
        out.println("            courses.forEach(course => { html += '<li>' + course + '</li>'; });");
        out.println("            html += '</ul>';");
        out.println("            courseListDiv.innerHTML = html;");
        out.println("            subjectsSection.classList.add('hidden');");
        out.println("            coursesSection.classList.remove('hidden');");
        out.println("        }");

        out.println("        subjectCards.forEach(card => {");
        out.println("            card.addEventListener('click', function() {");
        out.println("                const name = this.querySelector('.subject-name').textContent.trim();");
        out.println("                showCourses(name);");
        out.println("            });");
        out.println("        });");

        out.println("        backToSubjectsLink.addEventListener('click', function() {");
        out.println("            coursesSection.classList.add('hidden');");
        out.println("            subjectsSection.classList.remove('hidden');");
        out.println("            searchInput.value = '';");
        out.println("            subjectCards.forEach(card => card.classList.remove('hidden'));");
        out.println("        });");
        out.println("    </script>");
        out.println("</body>");
        out.println("</html>");
    }
}