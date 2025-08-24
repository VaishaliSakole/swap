package bankaccount_override;

public class cheakingaccount extends bankaccount {
	@Override
	double withdraw() {
		balence-=amount;
		return balence;
	}

}
