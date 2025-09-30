<template> 


    <div>
        <div class="row card-container">
            <div class="col subject-card" v-for="subject in subjects" :key="subject.subjectId">
                <div class="subject-info">
                
                         <div class="subject-image">
                            <img :src="require('@/assets/a01.png')" alt="Subject image" class="subject-img" />
                        </div>

        		<div class="subject-name"><a :href="'#subject/' +  subject.subjectId"  target="_blank" class="subject-link">{{ subject.name }}</a></div>
		  	        		<div class="subject-detail">{{ subject.description }}</div>
	  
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
        subjects: Array,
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

.subject-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.subject-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.subject-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.subject-info {
    margin-top: 0px;
}

.subject-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.subject-details p {
    margin-top: 0px;
    text-align: left;
}

.subject-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.subject-image {
	height: 200px;

}

.subject-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
