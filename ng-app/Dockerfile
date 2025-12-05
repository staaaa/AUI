# 1. Take node image
FROM node:23-alpine as builder

# 2. Create workdir ng-app 
WORKDIR /ng-app

# 3. Copy package.json and package-lock.json
COPY package*.json ./

# 4. Install dependecies
RUN npm ci

# 5. Copy all files into workdir
COPY . .

# 6. Build angular project
RUN npm run build 

# 7. Take nginx image
FROM nginx:alpine

# 8. Copy built site into nginx directories and copy nginx configuration
COPY --from=builder /ng-app/dist/ng-app/browser /usr/share/nginx/html
COPY nginx.conf /etc/nginx/conf.d/default.conf

# 9. Expose port 80
EXPOSE 80

# 10. Turn on nginx
CMD ["nginx", "-g", "daemon off;"]

# INFO
# WE DIVIDE INSTALING DEPENDENCIES AND BUILDING APP SO THAT WHENEVER 
# SOURCE CODE CHANGES, WE START FROM BUILDING APP AND WE DO NOT INSTALL
# DEPENDENCIES ONCE AGAIN!