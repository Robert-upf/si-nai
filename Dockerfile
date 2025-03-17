# Imatge de la que partim
 
FROM 462481490347.dkr.ecr.eu-west-1.amazonaws.com/tomcat-corretto11:development
 
# Instruccions per copiar el nostre war
 
RUN mkdir $CATALINA_HOME/webapps/nai
 
COPY ./nai.war $CATALINA_HOME/webapps/nai
 
# Instruccions per deplegar
 
RUN cd $CATALINA_HOME/webapps/nai && jar xvf nai.war && rm nai.war && chown -R tomcat:tomcat *
 
# Afegim una etiqueta
 
LABEL app nai