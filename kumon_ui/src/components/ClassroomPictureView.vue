<template> 


    <div>
        <div class="row card-container">
            <div class="col classroom-card" v-for="classroom in classrooms" :key="classroom.classroomId">
                <div class="classroom-info">
                
                         <div class="classroom-image">
                            <img :src="require('@/assets/a01.png')" alt="Classroom image" class="classroom-img" />
                        </div>

        		<div class="classroom-name"><a :href="'#classroom/' +  classroom.classroomId"  target="_blank" class="classroom-link">{{ classroom.location }}</a></div>
		  	        		<div class="classroom-detail">{{ classroom.capacity }}</div>
	        		<div class="classroom-detail">{{ classroom.resources }}</div>
	  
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
        classrooms: Array,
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

.classroom-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.classroom-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.classroom-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.classroom-info {
    margin-top: 0px;
}

.classroom-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.classroom-details p {
    margin-top: 0px;
    text-align: left;
}

.classroom-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.classroom-image {
	height: 200px;

}

.classroom-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
