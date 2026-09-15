package gov.epa.databases.dev_qsar.qsar_models.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import gov.epa.databases.dev_qsar.qsar_datasets.entity.Splitting;
import gov.epa.endpoints.models.ModelPrediction;



@Entity
@Table(name="predictions_ad_estimates", uniqueConstraints={@UniqueConstraint(columnNames = {"fk_ad_method_id", "fk_predictions_id"})})
public class PredictionsADEstimates {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;

	@NotNull(message="Applicability Domain Method required")
	@ManyToOne
	@JoinColumn(name="fk_ad_method_id")
	private MethodAD adMethod;

	@NotNull(message="Prediction required")
	@ManyToOne
	@JoinColumn(name="fk_predictions_id")
	private Prediction prediction;

	@NotNull(message="Applicability value required")
	@Column(name="applicability_value")
	private Double applicabilityValue;

	@NotNull(message="Conclusion required")
	@Column(name="conclusion")
	private String conclusion;

	@NotNull(message="Reasoning required")
	@Column(name="reasoning")
	private String reasoning;

	@Column(name="updated_at")
	@UpdateTimestamp
	@Temporal(TemporalType.TIMESTAMP)
	private Date updatedAt;
	
	@Column(name="updated_by")
	private String updatedBy;
	
	@Column(name="created_at")
	@CreationTimestamp
	@Temporal(TemporalType.TIMESTAMP)
	private Date createdAt;
	
	@NotNull(message="Creator required")
	@Column(name="created_by")
	private String createdBy;

	public PredictionsADEstimates() {}
	
	public PredictionsADEstimates(MethodAD adMethod, Prediction prediction, Double applicabilityValue, String conclusion, String reasoning, String createdBy) {
		this.setAdMethod(adMethod);
		this.setPrediction(prediction);
		this.setApplicabilityValue(applicabilityValue);
		this.setConclusion(conclusion);
		this.setReasoning(reasoning);
		this.setCreatedBy(createdBy);
		this.setUpdatedBy(createdBy);
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public MethodAD getAdMethod() {
		return adMethod;
	}

	public void setAdMethod(MethodAD adMethod) {
		this.adMethod = adMethod;
	}

	public Prediction getPrediction() {
		return prediction;
	}

	public void setPrediction(Prediction prediction) {
		this.prediction = prediction;
	}

	public Date getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Double getApplicabilityValue() {
		return applicabilityValue;
	}

	public void setApplicabilityValue(Double applicabilityValue) {
		this.applicabilityValue = applicabilityValue;
	}

	public String getConclusion() {
		return conclusion;
	}

	public void setConclusion(String conclusion) {
		this.conclusion = conclusion;
	}

	public String getReasoning() {
		return reasoning;
	}

	public void setReasoning(String reasoning) {
		this.reasoning = reasoning;
	}

}
