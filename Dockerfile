FROM devopsedu/webapp:latest
RUN rm -f /var/www/html/index.html
COPY website/ /var/www/html/
EXPOSE 80
ENTRYPOINT []
CMD ["/usr/sbin/apache2ctl", "-D", "FOREGROUND"]
