
package org.myassignment.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UosTimetableDto {

    @JsonProperty("YEAR")
    private String year;

    @JsonProperty("TERM")
    private String term;

    @JsonProperty("SUBJECT_NO")
    private String subjectNo;

    @JsonProperty("SUBJECT_NM")
    private String subjectName;

    @JsonProperty("DVCL_NO")
    private String divisionNo;

    @JsonProperty("SHYR")
    private Integer schoolYear;

    @JsonProperty("SUBJECT_DIV2")
    private String subjectDiv2;

    @JsonProperty("SUBJECT_DIV")
    private String subjectDiv;

    @JsonProperty("SUB_DEPT")
    private String subDept;

    @JsonProperty("DAY_NIGHT_NM")
    private String dayNightName;

    @JsonProperty("CREDIT")
    private Integer credit;

    @JsonProperty("CLASS_NM")
    private String className;

    @JsonProperty("PROF_KOR_NM")
    private String professorName;

    @JsonProperty("CLASS_TYPE")
    private String classType;

    @JsonProperty("ETC_PERMIT_YN")
    private String etcPermitYn;

    @JsonProperty("SEC_PERMIT_YN")
    private String secPermitYn;
    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }
    public String getTerm() { return term; }
    public void setTerm(String term) { this.term = term; }
    public String getSubjectNo() { return subjectNo; }
    public void setSubjectNo(String subjectNo) { this.subjectNo = subjectNo; }
    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }
    public String getDivisionNo() { return divisionNo; }
    public void setDivisionNo(String divisionNo) { this.divisionNo = divisionNo; }
    public Integer getSchoolYear() { return schoolYear; }
    public void setSchoolYear(Integer schoolYear) { this.schoolYear = schoolYear; }
    public String getSubjectDiv2() { return subjectDiv2; }
    public void setSubjectDiv2(String subjectDiv2) { this.subjectDiv2 = subjectDiv2; }
    public String getSubjectDiv() { return subjectDiv; }
    public void setSubjectDiv(String subjectDiv) { this.subjectDiv = subjectDiv; }
    public String getSubDept() { return subDept; }
    public void setSubDept(String subDept) { this.subDept = subDept; }
    public String getDayNightName() { return dayNightName; }
    public void setDayNightName(String dayNightName) { this.dayNightName = dayNightName; }
    public Integer getCredit() { return credit; }
    public void setCredit(Integer credit) { this.credit = credit; }
    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }
    public String getProfessorName() { return professorName; }
    public void setProfessorName(String professorName) { this.professorName = professorName; }
    public String getClassType() { return classType; }
    public void setClassType(String classType) { this.classType = classType; }
    public String getEtcPermitYn() { return etcPermitYn; }
    public void setEtcPermitYn(String etcPermitYn) { this.etcPermitYn = etcPermitYn; }
    public String getSecPermitYn() { return secPermitYn; }
    public void setSecPermitYn(String secPermitYn) { this.secPermitYn = secPermitYn; }
}
