
FROM nginx:1.18.0

COPY dist /etc/nginx/html
COPY nginx.conf /etc/nginx/


EXPOSE 80


ENTRYPOINT ["nginx"]
CMD ["-g","daemon off;"]


