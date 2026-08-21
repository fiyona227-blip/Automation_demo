package oops;

public class EncapsulationPg {
	
private int candidateId;
private String candidateName;



	public int getCandidateId() {
	return candidateId;
}



public void setCandidateId(int candidateId) {
	this.candidateId = candidateId;
}



public String getCandidateName() {
	return candidateName;
}



public void setCandidateName(String candidateName) {
	this.candidateName = candidateName;
}



	public static void main(String[] args) {
		EncapsulationPg ob=new EncapsulationPg();
		ob.setCandidateId(1);
		ob.setCandidateName("Fiyona");
		ob.getCandidateId();
		ob.getCandidateName();
		
		System.out.println("Candidate Name:"+ob.getCandidateName());
		System.out.println("Candidate Id:"+ob.getCandidateId());
		
	}

}
