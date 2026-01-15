package com.tka.jan14;

public class RCB_Players {
	
	private int pid,jno,wickets,runs;
	private String tname,pname;
	private String specality;

	public RCB_Players() {
		super();
	}
	
	public RCB_Players(int pid, int jno, int wickets, int runs, String tname, String pname, String specality) {
		super();
		this.pid = pid;
		this.jno = jno;
		this.wickets = wickets;
		this.runs = runs;
		this.tname = tname;
		this.pname = pname;
		this.specality = specality;
	}
	
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public int getJno() {
		return jno;
	}
	public void setJno(int jno) {
		this.jno = jno;
	}
	public int getWickets() {
		return wickets;
	}
	public void setWickets(int wickets) {
		this.wickets = wickets;
	}
	public int getRuns() {
		return runs;
	}
	public void setRuns(int runs) {
		this.runs = runs;
	}
	public String getTname() {
		return tname;
	}
	public void setTname(String tname) {
		this.tname = tname;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public String getSpecality() {
		return specality;
	}
	public void setSpecality(String specality) {
		this.specality = specality;
	}
	
	@Override
	public String toString() {
		return "Players_RCB [pid=" + pid + ", jno=" + jno + ", wickets=" + wickets + ", runs=" + runs + ", tname="
				+ tname + ", pname=" + pname + ", specality=" + specality + "]";
	}

}
