package edu.upf.nai.model.utils;

import java.util.List;
import java.util.Map;

import lombok.Data;

@Data
public class EmailBody {
	
	String source;
	String detailType;
	String sender;
	List<String> toAddresses;
	List<String> ccAddresses;
	List<String> bccAddresses;
	List<String> replyToAddresses;
	String template;
	Map<String, String> values;
	Map<String, String> extraInfo;
}