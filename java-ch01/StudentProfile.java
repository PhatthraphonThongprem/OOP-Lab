// File: StudentProfile.java  (Lab 1 - java-ch01)
// 02739212 Principles of Object-Oriented Programming
// Starter code (90-min plan): Parts A-E, F2, G1, H2 are complete. Write TODO 0, F1, G2, H1, I1, I2.
import java.util.ArrayList;   // ArrayList is in package java.util

public class StudentProfile {
    public static void main(String[] args) {
        // Constants: final means the value cannot be changed later
        final double PASS_SCORE = 50.0; // ค่าคงที่ (final) , กําหนดค่าครั้งเดียวแล้วเปลี่ยนไม่ได้นิยมตั้งชื่อด้วยตัวพิมพ์ใหญ่คั่นด้วย
        final double EXCELLENT_SCORE = 80.0;
        final double BONUS = 5.0;
        final int FINAL_YEAR = 4;

        // Part A: Variables (String is a reference type, the others are primitive)
        // TODO 0: change studentId to your 10-digit student ID and name to your English name
        String studentId = "6830202329";
        String name = "Phatthraphon Thongprem";
        int year = 4;
        double score = 49.5;
        boolean submitted = false;

        System.out.println("=== Student Profile ===");
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Name length: " + name.length());
        System.out.println("Year: " + year);
        System.out.println("Score: " + score);
        System.out.println("Submitted: " + submitted);

        // Part B: Operators
        int yearsLeft = FINAL_YEAR - year;
        double scoreWithBonus = score + BONUS;
        boolean isPassing = score >= PASS_SCORE;
        boolean eligible = isPassing && submitted;
        boolean needsFollowUp = !submitted || score < PASS_SCORE;

        System.out.println("=== Operators ===");
        System.out.println("Years left: " + yearsLeft);
        System.out.println("Score with bonus: " + scoreWithBonus);
        System.out.println("7 / 2 = " + (7 / 2));
        System.out.println("7 / 2.0 = " + (7 / 2.0));
        System.out.println("7 % 2 = " + (7 % 2));
        System.out.println("Passing: " + isPassing);
        System.out.println("Eligible: " + eligible);
        System.out.println("Needs follow-up: " + needsFollowUp);

        // Part C: Type Casting
        int scoreAsInt = (int) score;      // narrowing: the fraction is cut off
        double yearAsDouble = year;        // widening: no cast needed

        System.out.println("=== Type Casting ===");
        System.out.println("Score before casting: " + score);
        System.out.println("Score after casting to int: " + scoreAsInt);
        System.out.println("Year as double: " + yearAsDouble);

        // Part D: Control Flow - if/else
        System.out.println("=== Control Flow ===");
        if (submitted) {
            System.out.println("Status: submitted");
        } else {
            System.out.println("Status: not submitted");
        }

        if (score >= EXCELLENT_SCORE) {
            System.out.println("Level: Excellent");
        } else if (score >= PASS_SCORE) {
            System.out.println("Level: Pass");
        } else {
            System.out.println("Level: Needs improvement");
        }

        // Part E: Control Flow - for loop
        for (int y = year; y <= FINAL_YEAR; y++) {
            System.out.println("Plan for year " + y);
        }

        // Part F: switch
        System.out.println("=== Switch ===");
        // TODO F1: use switch (year) to set yearLabel
        //          1 = Freshman, 2 = Sophomore, 3 = Junior, 4 = Senior, other = Unknown
        //(F1) ใช้switch (year) กําหนดค่า yearLabel ตามตารางที่ 3 ทุก case ต้องมีbreak และต้องมีdefault
        String yearLabel = "";
        switch (year) {
            case 1:
                yearLabel = "Freshman";
                break;
            case 2:
                yearLabel = "Sophomore";
                break;
            case 3:
                yearLabel = "Junior";
                break;
            case 4:
                yearLabel = "Senior";
                break;
            default:
                yearLabel = "Unknown";
        }
        System.out.println("Year label: " + yearLabel);

        // F2: score / 5 gives a band 0-20; several case labels can share one result
        //(ศึกษาตัวอย่าง F2) อ่านโค้ดส่วน switch (band) ที่จัดเตรียมไว้ในไฟล์ตั้งต้น สังเกตการใช้(int)(score / 5) และการใช้หลาย case ร่วมกันโดยไม่มีbreak คั่น
        int band = (int) (score / 5);
        String grade = "";
        switch (band) {
            case 20:
            case 19:
            case 18:
            case 17:
            case 16:
                grade = "A";
                break;
            case 15:
                grade = "B+";
                break;
            case 14:
                grade = "B";
                break;
            case 13:
                grade = "C+";
                break;
            case 12:
                grade = "C";
                break;
            case 11:
                grade = "D+";
                break;
            case 10:
                grade = "D";
                break;
            default:
                grade = "F";
        }
        System.out.println("Grade band: " + band);
        System.out.println("Grade: " + grade);

        // Part G: Array + for loop
        System.out.println("=== Array ===");
        double[] subjectScores = {score, 64.0, 45.0, 91.5, 42.5};
        System.out.println("Number of subjects: " + subjectScores.length);

        // G1: one pass over the array to find sum, max and min
        double sum = 0.0;
        double max = subjectScores[0];
        double min = subjectScores[0];
        for (int i = 0; i < subjectScores.length; i++) {
            sum += subjectScores[i];
            if (subjectScores[i] > max) {
                max = subjectScores[i];
            }
            if (subjectScores[i] < min) {
                min = subjectScores[i];
            }
        }
        double average = sum / subjectScores.length;
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);

        int firstFailIndex = -1;
        int checked = 0;
        // TODO G2: use a for loop with break to find the first score below PASS_SCORE
        //          (count every subject you check in checked)
        for (int i = 0; i < subjectScores.length; i++) {
            checked++;
            if (subjectScores[i] < PASS_SCORE) {
                firstFailIndex = i;
                break;
            }
        }
        System.out.println("First failing index: " + firstFailIndex);
        System.out.println("Subjects checked: " + checked);

        // Part H: ArrayList + continue
        System.out.println("=== ArrayList ===");
        ArrayList<Double> passedScores = new ArrayList<>();
        // TODO H1: use a for loop with continue to add only scores >= PASS_SCORE into passedScores
        for (int i = 0; i < subjectScores.length; i++) {
            if (subjectScores[i] < PASS_SCORE) {
                continue;
            }
            passedScores.add(subjectScores[i]);
        }
        System.out.println("Passed scores: " + passedScores);
        System.out.println("Passed count: " + passedScores.size());

        // H2: enhanced for loop to add up the ArrayList
        double passedSum = 0.0;
        for (double s : passedScores) {
            passedSum += s;
        }
        if (passedScores.size() > 0) {
            System.out.printf("Passed average: %.2f%n", passedSum / passedScores.size());
        } else {
            System.out.println("Passed average: none");
        }

        // Part I: while and do-while
        System.out.println("=== While / Do-While ===");
        double projected = score;
        int bonusRounds = 0;
        // TODO I1: use a while loop to add BONUS to projected until projected >= EXCELLENT_SCORE
        //          (count each round in bonusRounds)
        while (projected < EXCELLENT_SCORE) {
            projected += BONUS;
            bonusRounds++;
        }
        System.out.println("Bonus rounds to Excellent: " + bonusRounds);

        int semester = 1;
        // TODO I2: use a do-while loop to print "Semester review " + semester
        //          and increment semester while semester <= yearsLeft * 2
        do {
            System.out.println("Semester review " + semester);
            semester++;
        } while (semester <= yearsLeft * 2);
    }
}
