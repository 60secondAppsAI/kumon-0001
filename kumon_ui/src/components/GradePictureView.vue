<template> 


    <div>
        <div class="row card-container">
            <div class="col grade-card" v-for="grade in grades" :key="grade.gradeId">
                <div class="grade-info">
                
                         <div class="grade-image">
                            <img :src="require('@/assets/a01.png')" alt="Grade image" class="grade-img" />
                        </div>

        		<div class="grade-name"><a :href="'#grade/' +  grade.gradeId"  target="_blank" class="grade-link">{{ grade.score }}</a></div>
		  	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        grades: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.grade-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.grade-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.grade-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.grade-info {
    margin-top: 0px;
}

.grade-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.grade-details p {
    margin-top: 0px;
    text-align: left;
}

.grade-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.grade-image {
	height: 200px;

}

.grade-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
