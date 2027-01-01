package springUsingAnnotation.Example2;


import org.springframework.stereotype.Component;

@Component
public class LoanService {

    public void applyLoan() {
        System.out.println("Loan application submitted successfully");
    }
}