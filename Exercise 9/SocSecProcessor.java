import java.util.Scanner;

public class SocSecProcessor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            // Read user input
            System.out.print("Name? ");
            String name = sc.nextLine();
            System.out.print("SSN? ");
            String ssn = sc.nextLine();

            try {
                // isValid will return true for valid SSNs and throw SocSecException for invalid ones
                if (isValid(ssn)) {
                    System.out.println(name + " " + ssn + " is valid");
                } else {
                    // Defensive: unreachable because isValid throws on invalid SSNs
                    System.out.println("Invalid the social security number");
                }
            } catch (SocSecException e) {
                // On exception, print the entered name and SSN followed by the error message
                System.out.println(name + " " + ssn);
                System.out.println(e.getMessage());
            }

            // Ask user whether to continue
            System.out.print("Continue? ");
            String cont = sc.nextLine();
            if (cont.length() == 0 || Character.toLowerCase(cont.charAt(0)) != 'y') {
                break; // exit loop
            }
        }
        sc.close();
    }

    /**
     * Validate the format of an SSN. The method throws a SocSecException when
     * the SSN fails a specific validation rule. If the SSN is valid this
     * method returns true.
     *
     * @param ssn the social security number string to validate
     * @return true when the SSN is valid
     * @throws SocSecException with a short error description when validation fails
     */
    public static boolean isValid(String ssn) throws SocSecException {
        // 1) Check overall length first
        if (ssn == null || ssn.length() != 11) {
            throw new SocSecException("wrong number of characters");
        }

        // 2) Check that dashes are in the correct positions (index 3 and 6)
        if (ssn.charAt(3) != '-' || ssn.charAt(6) != '-') {
            throw new SocSecException("dashes at wrong positions");
        }

        // 3) Ensure every other character (except the dashes) is a digit
        for (int i = 0; i < ssn.length(); i++) {
            if (i == 3 || i == 6) {
                // skip the dash positions
                continue;
            }
            char c = ssn.charAt(i);
            if (!Character.isDigit(c)) {
                throw new SocSecException("contains a character that is not a digit");
            }
        }

        // All checks passed
        return true;
    }
}
