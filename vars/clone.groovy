def call(String url, String branch){
  echo "This is code clonning"
  git url: "${url}", branch: "${branch}"
  echo "Clone code success"
}
