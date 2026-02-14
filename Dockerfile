FROM tomcat:9.0.115-jre21
WORKDIR /usr/local/tomcat/webapps/
COPY target/*.war app.war
EXPOSE 8080
CMD ["catalina.sh", "run"]