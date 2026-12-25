import java.awt.Image;
import javax.swing.*;

public class gpacalculator {

    static void msg(String message, ImageIcon logo) {
        JOptionPane.showMessageDialog(
            null,
            message,
            "Academic queries",
            JOptionPane.INFORMATION_MESSAGE,
            logo
        );
    }

    static String input(String message, ImageIcon logo) {
        Object result = JOptionPane.showInputDialog(
            null,
            message,
            "Academic queries",
            JOptionPane.QUESTION_MESSAGE,
            logo,
            null,
            null
        );

        return result == null ? null : result.toString();
    }

    public static void main(String[] args) {
        String names;

        ImageIcon original = new ImageIcon("Image.png");

        Image image = original.getImage();

        Image resized = image.getScaledInstance(
            50, 50,
            Image.SCALE_SMOOTH
        );

        ImageIcon logo = new ImageIcon(resized);

        int loop;

        do {

            String name;

            int k1 = 0;
            float k2 = 1, k3 = 0;

            msg("Welcome to GITAM GPA Calculator", logo);

            names = input("Please Enter your Name", logo);

            String[] options = {
                "SGPA Calculator",
                "Subject Grade",
                "CGPA Calculator",
                "Attendance Planner"
            };

            int choice = JOptionPane.showOptionDialog(
                null,
                "What do you want to calculate?",
                "GITAM GPA Calculator",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                logo,
                options,
                options[0]
            );

            switch (choice) {

                // CASE 0: SGPA CALCULATOR

                case 0: {

                    int gradesum = 0;
                    int creditsum = 0;

                    int sem = Integer.parseInt(
                        input("Which semester's grade are you currently calculating?", logo)
                    );

                    int sub = Integer.parseInt(
                        input("How many subjects do you have in this semester?", logo)
                    );

                    msg("Grade Chart\nO = 10\nA+ = 9\nA = 8\nB+ = 7\nB = 6\nI = 5", logo);

                    for (int i = 1; i <= sub; i++) {

                        if (i == 1) {
                            name = input("Enter the " + i + "st subject name", logo);
                        }
                        else if (i == 2) {
                            name = input("Enter the " + i + "nd subject name", logo);
                        }
                        else if (i == 3) {
                            name = input("Enter the " + i + "rd subject name", logo);
                        }
                        else {
                            name = input("Enter the " + i + "th subject name", logo);
                        }

                        int grade = Integer.parseInt(
                            input("Your grade in " + name + " is =", logo)
                        );

                        int cred = Integer.parseInt(
                            input("Credits of this subject", logo)
                        );

                        gradesum += grade * cred;
                        creditsum += cred;
                    }

                    float sgpa = (float) gradesum / creditsum;

                    msg("Semester " + sem + " SGPA: " + String.format("%.2f", sgpa), logo);

                    break;
                }


                // CASE 1: SUBJECT GRADE

                case 1: {

                    msg("Grade Chart\nO\nA+\nA\nB+\nB\nI", logo);

                    String subnamek = input("Enter the subject name", logo);

                    String ses1 = input("Enter the grade you got in Sessional 1", logo);

                    int ses1g;

                    if (ses1.equalsIgnoreCase("O"))
                        ses1g = 10;
                    else if (ses1.equalsIgnoreCase("A+"))
                        ses1g = 9;
                    else if (ses1.equalsIgnoreCase("A"))
                        ses1g = 8;
                    else if (ses1.equalsIgnoreCase("B+"))
                        ses1g = 7;
                    else if (ses1.equalsIgnoreCase("B"))
                        ses1g = 6;
                    else if (ses1.equalsIgnoreCase("I"))
                        ses1g = 5;
                    else {
                        msg("Hey " + names + ", please enter a valid grade!", logo);
                        break;
                    }


                    String inte = input("Enter the grade you got in Internals", logo);

                    int integ;

                    if (inte.equalsIgnoreCase("O"))
                        integ = 10;
                    else if (inte.equalsIgnoreCase("A+"))
                        integ = 9;
                    else if (inte.equalsIgnoreCase("A"))
                        integ = 8;
                    else if (inte.equalsIgnoreCase("B+"))
                        integ = 7;
                    else if (inte.equalsIgnoreCase("B"))
                        integ = 6;
                    else if (inte.equalsIgnoreCase("I"))
                        integ = 5;
                    else {
                        msg("Hey " + names + ", please enter a valid grade!", logo);
                        break;
                    }


                    String ses2 = input("Enter the grade you got in Sessional 2", logo);

                    int ses2g;

                    if (ses2.equalsIgnoreCase("O"))
                        ses2g = 10;
                    else if (ses2.equalsIgnoreCase("A+"))
                        ses2g = 9;
                    else if (ses2.equalsIgnoreCase("A"))
                        ses2g = 8;
                    else if (ses2.equalsIgnoreCase("B+"))
                        ses2g = 7;
                    else if (ses2.equalsIgnoreCase("B"))
                        ses2g = 6;
                    else if (ses2.equalsIgnoreCase("I"))
                        ses2g = 5;
                    else {
                        msg("Hey " + names + ", please enter a valid grade!", logo);
                        break;
                    }


                    float ses1gg = 0.30f * ses1g;
                    float ses2gg = 0.45f * ses2g;
                    float integg = 0.25f * integ;

                    float overg = ses1gg + ses2gg + integg;


                    if (overg >= 9.1 && overg <= 10.0)
                        msg(subnamek + ": O", logo);

                    else if (overg >= 8.1 && overg <= 9.0)
                        msg(subnamek + ": A+", logo);

                    else if (overg >= 7.1 && overg <= 8.0)
                        msg(subnamek + ": A", logo);

                    else if (overg >= 6.1 && overg <= 7.0)
                        msg(subnamek + ": B+", logo);

                    else if (overg >= 5.1 && overg <= 6.0)
                        msg(subnamek + ": B", logo);

                    else
                        msg("You have failed in " + subnamek, logo);


                    break;
                }


                // CASE 2: CGPA CALCULATOR

                case 2: {

                    int semnum = Integer.parseInt(
                        input("Which semester are you currently in?", logo)
                    );

                    for (int z = 1; z < semnum; z++) {

                        int totcredk = Integer.parseInt(
                            input("Enter your " + z + " semester total credits", logo)
                        );

                        k1 += totcredk;

                        float totsgpa = Float.parseFloat(
                            input("Enter your " + z + " semester SGPA", logo)
                        );

                        k2 = totsgpa * totcredk;

                        k3 += k2;
                    }

                    if (k1 > 0) {
                        msg("CGPA: " + String.format("%.2f", k3 / k1), logo);
                    }
                    else {
                        msg("No semester credits entered!", logo);
                    }

                    break;
                }


                // CASE 3: ATTENDANCE PLANNER

                case 3: {

                    int d = 0, n = 0;

                    int realsem = Integer.parseInt(
                        input("How many subjects do you have in this semester?", logo)
                    );

                    for (int i = 1; i <= realsem; i++) {

                        if (i == 1) {
                            name = input("Enter the " + i + "st subject name", logo);
                        }
                        else if (i == 2) {
                            name = input("Enter the " + i + "nd subject name", logo);
                        }
                        else if (i == 3) {
                            name = input("Enter the " + i + "rd subject name", logo);
                        }
                        else {
                            name = input("Enter the " + i + "th subject name", logo);
                        }

                        int classes = Integer.parseInt(
                            input("How many classes do you have in " + name + " this semester?", logo)
                        );

                        int bunk = Integer.parseInt(
                            input("How many classes have you bunked till now in " + name + "?", logo)
                        );

                        d += classes;
                        n += bunk;
                    }

                    int req = Integer.parseInt(
                        input("How much attendance do you want to maintain in this semester?", logo)
                    );

                    if (req > 0 && req <= 100) {

                        int att = (int) (d * (100 - req) / 100.0);

                        int totbunk = att - n;

                        if (totbunk >= 0) {
                            msg(
                                "You can still bunk " + totbunk +
                                " classes to maintain your attendance at " + req + "%.",
                                logo
                            );
                        }
                        else {
                            msg(
                                "You have already exceeded your bunk limit by " + (-totbunk) + " classes!",
                                logo
                            );
                        }
                    }
                    else {
                        msg("Hey " + names + ", please enter valid attendance!", logo);
                    }

                    break;
                }


                default: {

                    msg("Hey " + names + ", please select a valid option!", logo);

                }

            }


            loop = Integer.parseInt(
                input("Do you want to calculate again?\n1. Yes\n2. No", logo)
            );

            if (loop != 1 && loop != 2) {

                msg(names + ", invalid option again? 😞", logo);

                break;
            }

        } while (loop != 2);


        msg("OK BYE , "+names+ ".......", logo);

    }
}