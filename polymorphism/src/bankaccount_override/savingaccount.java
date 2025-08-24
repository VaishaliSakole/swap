package bankaccount_override;

public class savingaccount extends bankaccount {

@Override
double withdraw() {
return	balence-=amount;
	
}
}
